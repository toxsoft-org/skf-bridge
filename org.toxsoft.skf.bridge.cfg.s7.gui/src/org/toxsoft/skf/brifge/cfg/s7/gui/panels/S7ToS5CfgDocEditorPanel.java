package org.toxsoft.skf.brifge.cfg.s7.gui.panels;

import static org.toxsoft.core.tsgui.bricks.actions.ITsStdActionDefs.*;
import static org.toxsoft.core.tslib.av.impl.AvUtils.*;
import static org.toxsoft.core.tslib.utils.TsLibUtils.*;
import static org.toxsoft.skf.brifge.cfg.s7.gui.l10n.ISkBridgeCfgS7GuiSharedResources.*;
import static org.toxsoft.skf.brifge.cfg.s7.gui.panels.IPackageConstants.*;

import java.io.*;
import java.nio.file.*;

import org.eclipse.swt.*;
import org.eclipse.swt.custom.*;
import org.eclipse.swt.widgets.*;
import org.jopendocument.dom.spreadsheet.*;
import org.toxsoft.core.tsgui.bricks.actions.*;
import org.toxsoft.core.tsgui.bricks.ctx.*;
import org.toxsoft.core.tsgui.bricks.ctx.impl.*;
import org.toxsoft.core.tsgui.dialogs.*;
import org.toxsoft.core.tsgui.dialogs.datarec.*;
import org.toxsoft.core.tsgui.graphics.icons.*;
import org.toxsoft.core.tsgui.m5.*;
import org.toxsoft.core.tsgui.m5.gui.*;
import org.toxsoft.core.tsgui.m5.gui.mpc.*;
import org.toxsoft.core.tsgui.m5.gui.mpc.impl.*;
import org.toxsoft.core.tsgui.m5.gui.panels.*;
import org.toxsoft.core.tsgui.m5.gui.panels.impl.*;
import org.toxsoft.core.tsgui.m5.gui.viewers.*;
import org.toxsoft.core.tsgui.m5.model.*;
import org.toxsoft.core.tsgui.m5.model.impl.*;
import org.toxsoft.core.tsgui.panels.*;
import org.toxsoft.core.tsgui.panels.toolbar.*;
import org.toxsoft.core.tsgui.utils.layout.*;
import org.toxsoft.core.tsgui.widgets.*;
import org.toxsoft.core.tsgui.widgets.contrib.*;
import org.toxsoft.core.tslib.av.list.*;
import org.toxsoft.core.tslib.bricks.filter.*;
import org.toxsoft.core.tslib.bricks.strid.more.*;
import org.toxsoft.core.tslib.coll.*;
import org.toxsoft.core.tslib.coll.impl.*;
import org.toxsoft.core.tslib.gw.gwid.*;
import org.toxsoft.core.tslib.gw.skid.*;
import org.toxsoft.core.tslib.utils.errors.*;
import org.toxsoft.core.tslib.utils.logs.impl.*;
import org.toxsoft.skf.bridge.cfg.modbus.gui.km5.*;
import org.toxsoft.skf.bridge.cfg.modbus.gui.type.*;
import org.toxsoft.skf.bridge.cfg.modbus.gui.utils.*;
import org.toxsoft.skf.bridge.cfg.opcua.gui.km5.*;
import org.toxsoft.skf.bridge.cfg.opcua.gui.panels.*;
import org.toxsoft.skf.bridge.cfg.opcua.gui.utils.*;
import org.toxsoft.skf.brifge.cfg.s7.gui.km5.*;
import org.toxsoft.skf.brifge.cfg.s7.gui.type.*;
import org.toxsoft.skf.brifge.cfg.s7.gui.utils.*;
import org.toxsoft.uskat.core.api.objserv.*;
import org.toxsoft.uskat.core.connection.*;
import org.toxsoft.uskat.core.gui.conn.*;
import org.toxsoft.uskat.core.gui.km5.sded.*;

/**
 * Editor panel for creating, editing, deleting S7 bridges configurations.
 * <p>
 * S7 bridge configurations are provided by {@link S7ToS5CfgDocService#getCfgDocs()}. Instance of the service
 * {@link S7ToS5CfgDocService} is in the application context.
 * <p>
 * FIXME {@link S7ToS5CfgDocService} instance is created and put in context here, by this class. It is a <b>bad</b> idea
 * making this panel unusable twice (or more) in a single application. All E4 service initializations must be placed in
 * plugin initialization code (somewhere in <code>AddonXxx</code> or <code>QuantXxx</code>).
 * <p>
 * Contains:
 * <ul>
 * <li>left panel - editable list of bridge configurations provided by {@link S7ToS5CfgDocService#getCfgDocs()};</li>
 * <li>right tab folder - opens editor of the bridge configuration selected in left panel in separate TabItem.</li>
 * </ul>
 *
 * @author dima
 */
public class S7ToS5CfgDocEditorPanel
    extends TsPanel {

  final ISkConnection conn;

  IM5CollectionPanel<S7ToS5CfgDoc> s7ToS5DataCfgDocPanel;

  private CTabFolder tabFolder;

  private IMapEdit<S7ToS5CfgDoc, CTabItem> tabItemsMap = new ElemMap<>();

  private LabelContribution filterAddressLabel;

  /**
   * Constructor.
   * <p>
   * Constructor stores reference to the context, does not creates copy.
   *
   * @param aParent {@link Composite} - parent component
   * @param aContext {@link ITsGuiContext} - the context
   * @throws TsNullArgumentRtException any argument = <code>null</code>
   */
  public S7ToS5CfgDocEditorPanel( Composite aParent, ITsGuiContext aContext ) {
    super( aParent, aContext );
    this.setLayout( new BorderLayout() );
    ISkConnectionSupplier connSup = aContext.get( ISkConnectionSupplier.class );
    conn = connSup.defConn();

    IM5Domain m5 = conn.scope().get( IM5Domain.class );
    IM5Model<S7ToS5CfgDoc> model = m5.getModel( S7ToS5CfgDocM5Model.MODEL_ID, S7ToS5CfgDoc.class );

    S7ToS5CfgDocService docService = new S7ToS5CfgDocService( aContext );
    aContext.put( S7ToS5CfgDocService.class, docService );

    IM5LifecycleManager<S7ToS5CfgDoc> lm = new S7ToS5CfgDocM5LifecycleManager( model, docService );
    ITsGuiContext ctx = new TsGuiContext( aContext );
    ctx.params().addAll( aContext.params() );

    IMultiPaneComponentConstants.OPDEF_IS_ACTIONS_CRUD.setValue( ctx.params(), AV_TRUE );
    // добавляем в панель фильтр
    IMultiPaneComponentConstants.OPDEF_IS_FILTER_PANE.setValue( ctx.params(), AV_TRUE );

    MultiPaneComponentModown<S7ToS5CfgDoc> componentModown =
        new MultiPaneComponentModown<>( ctx, model, lm.itemsProvider(), lm ) {

          @Override
          protected ITsToolbar doCreateToolbar( ITsGuiContext aContext2, String aName, EIconSize aIconSize,
              IListEdit<ITsActionDef> aActs ) {
            aActs.add( ACDEF_SEPARATOR );
            aActs.add( ACDEF_EDIT_UNITS );
            ITsToolbar toolbar = super.doCreateToolbar( aContext2, aName, aIconSize, aActs );
            return toolbar;
          }

          @Override
          protected void doProcessAction( String aActionId ) {
            S7ToS5CfgDoc selDoc = selectedItem();
            switch( aActionId ) {
              case ACTID_EDIT_UNITS:
                editS7CfgDoc( selDoc );
                break;
              default:
                break;
            }
          }
        };

    s7ToS5DataCfgDocPanel = new M5CollectionPanelMpcModownWrapper<>( componentModown, false );

    SashForm sf = new SashForm( this, SWT.HORIZONTAL );
    s7ToS5DataCfgDocPanel.createControl( sf );
    // настраиваем активность кнопок
    componentModown.toolbar().getAction( ACDEF_EDIT_UNITS.id() ).setEnabled( false );
    componentModown.addTsSelectionListener( ( aSource, aSelectedItem ) -> {
      // просто активируем кнопку редактирования
      boolean enableRunBttn = (aSelectedItem != null);
      componentModown.toolbar().getAction( ACDEF_EDIT_UNITS.id() ).setEnabled( enableRunBttn );
    } );

    tabFolder = new CTabFolder( sf, SWT.BORDER );
    tabFolder.setLayout( new BorderLayout() );

    sf.setWeights( 300, 500 );

  }

  protected void editS7CfgDoc( S7ToS5CfgDoc aSelDoc ) {
    // if configuration is already edited, activate item and return
    CTabItem tabItem = tabItemsMap.findByKey( aSelDoc );
    if( tabItem != null ) {
      tabFolder.setSelection( tabItem );
      return;
    }

    // create new tab item to edit configuration
    tabItem = new CTabItem( tabFolder, SWT.CLOSE );
    tabItemsMap.put( aSelDoc, tabItem );
    tabItem.addDisposeListener( e -> tabItemsMap.removeByKey( aSelDoc ) );

    tabItem.setText( aSelDoc.nmName() );
    tabItem.setToolTipText( aSelDoc.description() );

    TsComposite frame = new TsComposite( tabFolder );
    frame.setLayout( new BorderLayout() );

    tabItem.setControl( frame );
    tabFolder.setSelection( tabItem );

    CTabFolder tabSubFolder = new CTabFolder( frame, SWT.BORDER );
    tabSubFolder.setLayoutData( BorderLayout.CENTER );

    // Создаём закладку для конфигурации связей S7-sk
    CTabItem tabCfgUnitsItem = new CTabItem( tabSubFolder, SWT.NONE );
    tabCfgUnitsItem.setText( STR_TAB_DATA_BINDINGS );
    tabCfgUnitsItem.setToolTipText( STR_TAB_DATA_BINDINGS_D );

    // Создаём закладку S7 devices ( по сути IP адресов )
    CTabItem tabIPAddrsItem = new CTabItem( tabSubFolder, SWT.NONE );
    tabIPAddrsItem.setText( STR_TAB_S7_DEVICES );
    tabIPAddrsItem.setToolTipText( STR_TAB_S7_DEVICES_D );

    ITsGuiContext ctx = new TsGuiContext( tsContext() );
    ctx.params().addAll( tsContext().params() );

    TsToolbar toolBar = new TsToolbar( ctx );
    toolBar.setIconSize( EIconSize.IS_24X24 );
    toolBar.addActionDef( ACDEF_CREATE_FROM_FILE );

    Control toolbarCtrl = toolBar.createControl( frame );
    toolbarCtrl.setLayoutData( BorderLayout.NORTH );

    IM5Domain m5 = conn.scope().get( IM5Domain.class );

    toolBar.addListener( aActionId -> {
      switch( aActionId ) {
        case ACTID_CREATE_FROM_FILE: {
          // запрашиваем файл у пользователя и создаем из него конфигурацию
          FileDialog dlg = new FileDialog( getShell() );
          // dlg.setFileName( fldObjects.getText() );
          dlg.setFilterExtensions( new String[] { "*.ods", "*.*" } ); //$NON-NLS-1$ //$NON-NLS-2$
          String srcFilePath = dlg.open();
          if( srcFilePath != null ) {
            generateL2Cfg( aSelDoc, srcFilePath );
          }

          // ModbusToS5CfgDocService service = ctx.get( ModbusToS5CfgDocService.class );
          // service.saveCfgDoc( aSelDoc );
          break;
        }
        default:
          break;
      }
    } );

    // IdChain defaultConnIdChain = connSup.getDefaultConnectionKey();
    IdChain defaultConnIdChain = ISkConnectionSupplier.DEF_CONN_ID;
    ctx.put( OpcToS5DataCfgUnitM5Model.OPCUA_BRIDGE_CFG_S5_CONNECTION, defaultConnIdChain );

    // Модель cвязи Gwid -> Simatic S7 tag
    IM5Model<OpcToS5DataCfgUnit> linksModel =
        m5.getModel( OpcToS5DataCfgUnitM5Model.MODEL_ID_TEMPLATE + ".s7", OpcToS5DataCfgUnit.class ); //$NON-NLS-1$

    // IMultiPaneComponentConstants.OPDEF_IS_DETAILS_PANE.setValue( ctx.params(), AV_TRUE );
    // IMultiPaneComponentConstants.OPDEF_DETAILS_PANE_PLACE.setValue( ctx.params(),
    // avValobj( EBorderLayoutPlacement.SOUTH ) );
    // IMultiPaneComponentConstants.OPDEF_IS_SUPPORTS_TREE.setValue( ctx.params(), AV_TRUE );
    IMultiPaneComponentConstants.OPDEF_IS_ACTIONS_CRUD.setValue( ctx.params(), AV_TRUE );
    // добавляем в панель фильтр
    IMultiPaneComponentConstants.OPDEF_IS_FILTER_PANE.setValue( ctx.params(), AV_TRUE );
    IMultiPaneComponentConstants.OPDEF_IS_ACTIONS_REORDER.setValue( ctx.params(), AV_TRUE );

    IM5LifecycleManager<OpcToS5DataCfgUnit> linksLm = new S7ToS5CfgUnitM5LifecycleManager( linksModel, aSelDoc );

    MultiPaneComponentModown<OpcToS5DataCfgUnit> linksMpc =
        new MultiPaneComponentModown<>( ctx, linksModel, linksLm.itemsProvider(), linksLm ) {

          @Override
          protected ITsToolbar doCreateToolbar( ITsGuiContext aContext, String aName, EIconSize aIconSize,
              IListEdit<ITsActionDef> aActs ) {
            // add func create copy
            int index = 1 + aActs.indexOf( ACDEF_ADD );
            aActs.insert( index, ACDEF_ADD_COPY );
            aActs.add( ACDEF_SEPARATOR );
            aActs.add( ACDEF_GENERATE_DEVCFG_FILE );
            aActs.add( ACDEF_GENERATE_DLMCFG_FILE );
            ITsToolbar toolbar = super.doCreateToolbar( aContext, aName, aIconSize, aActs );

            toolbar.addListener( aActionId -> {
              // nop
            } );

            toolbar.setIconSize( EIconSize.IS_24X24 );
            return toolbar;
          }

          @Override
          protected void doProcessAction( String aActionId ) {

            switch( aActionId ) {
              case ACTID_GENERATE_DEVCFG_FILE:
                BiL2CfgGenerator.setUnits( aSelDoc.dataUnits() );
                Path cfgFileFullPath = getPath4CfgFiles( aSelDoc );
                String fullPathName = cfgFileFullPath.toString() + ".devcfg";
                int errCode = BiL2CfgGenerator.generateDevCfgFile( fullPathName );
                if( errCode == 0 ) {
                  TsDialogUtils.info( getShell(), FMT_STR_FILE_GENERATION_SUCCESS, fullPathName );
                }
                else {
                  TsDialogUtils.error( getShell(), FMT_STR_FILE_GENERATION_FAIL, fullPathName );
                }
                break;
              case ACTID_GENERATE_DLMCFG_FILE:
                BiL2CfgGenerator.setUnits( aSelDoc.dataUnits() );
                cfgFileFullPath = getPath4CfgFiles( aSelDoc );
                fullPathName = cfgFileFullPath.toString() + ".dlmcfg";
                errCode = BiL2CfgGenerator.generateDlmCfgFile( fullPathName );
                if( errCode == 0 ) {
                  TsDialogUtils.info( getShell(), FMT_STR_FILE_GENERATION_SUCCESS, fullPathName );
                }
                else {
                  TsDialogUtils.error( getShell(), FMT_STR_FILE_GENERATION_FAIL, fullPathName );
                }

                break;
              case ACTID_ADD_COPY: {
                OpcToS5DataCfgUnit selected = tree().selectedItem();
                ITsDialogInfo cdi = doCreateDialogInfoToAddItem();
                IM5BunchEdit<OpcToS5DataCfgUnit> initVals = new M5BunchEdit<>( model() );
                initVals.fillFrom( selected, false );
                // новый strid
                initVals.set( OpcToS5DataCfgUnitM5Model.FID_STRID,
                    avStr( ModbusToS5CfgUnitM5LifecycleManager.generateStrid() ) );

                OpcToS5DataCfgUnit item =
                    M5GuiUtils.askCreate( tsContext(), model(), initVals, cdi, lifecycleManager() );
                if( item != null ) {
                  fillViewer( item );
                }
                break;
              }

              default:
                break;
            }
          }

        };

    IM5CollectionPanel<OpcToS5DataCfgUnit> opcToS5DataCfgUnitPanel =
        new M5CollectionPanelMpcModownWrapper<>( linksMpc, false );

    tabCfgUnitsItem.setControl( opcToS5DataCfgUnitPanel.createControl( tabSubFolder ) );
    // add label to display selected IP
    filterAddressLabel = new LabelContribution( "filterAddressLabelId", 200, EMPTY_STRING, SWT.NONE ); //$NON-NLS-1$
    linksMpc.toolbar().addContributionItem( filterAddressLabel );
    clearFilter( linksMpc.tree() );

    // select links tab
    tabSubFolder.setSelection( tabCfgUnitsItem );
  }

  static IAvList convertToAtomicList( IList<ModbusNode> aNodeList ) {
    IAvListEdit result = new AvList( new ElemArrayList<>() );
    for( ModbusNode node : aNodeList ) {
      result.add( avValobj( node ) );
    }
    return result;
  }

  void clearFilter( IM5TreeViewer<OpcToS5DataCfgUnit> aTreeViewer ) {
    aTreeViewer.filterManager().setFilter( ITsFilter.ALL );
    filterAddressLabel.label().setText( EMPTY_STRING );
    filterAddressLabel.label().setToolTipText( EMPTY_STRING );
  }

  private void generateL2Cfg( S7ToS5CfgDoc aSelDoc, String aSrcFilePath ) {
    File f = new File( aSrcFilePath );
    try {
      SpreadSheet sheet = SpreadSheet.createFromFile( f );

      int sheetCount = sheet.getSheetCount();

      BiL2CfgGenerator generator = new BiL2CfgGenerator();
      // BI L2 configuration
      // create S7 device
      String serverId = generator.createS7Device( aSelDoc.getIP_address(), aSelDoc.getRack(), aSelDoc.getSlot(),
          aSelDoc.description() );

      for( int i = 0; i < sheetCount; i++ ) {
        Sheet page = sheet.getSheet( i );
        LoggerUtils.debug( "Чтение страницы \"" + page.getName() + "\" таблицы объектов..." );
        S7Utils.parseL2Cfg( generator, page, serverId );
      }
      Path cfgFileFullPath = getPath4CfgFiles( aSelDoc );
      generator.createBiL2Config( cfgFileFullPath.toString() );
      aSelDoc.addDataUnits( generator.getUnits() );
      LoggerUtils.debug( "Конфигурационные файлы созданы, см. папку %s", cfgFileFullPath );

      S7ToS5CfgDocService service = tsContext().get( S7ToS5CfgDocService.class );
      service.saveCfgDoc( aSelDoc );

    }
    catch( Throwable ex ) {
      LoggerUtils.error( ex );
    }
  }

  private static Path getPath4CfgFiles( S7ToS5CfgDoc aSelDoc ) {
    Path dir;
    try {
      dir = Paths.get( aSelDoc.getL2Path().getCanonicalPath() );
      Path file = Paths.get( aSelDoc.getCfgFilesPrefix() );
      Path cfgFileFullPath = dir.resolve( file );
      return cfgFileFullPath;

    }
    catch( IOException ex ) {
      LoggerUtils.error( ex );
    }
    return null;
  }

}
