package org.toxsoft.skf.brifge.cfg.s7.gui.km5;

import static org.toxsoft.core.tsgui.m5.IM5Constants.*;
import static org.toxsoft.core.tsgui.m5.gui.mpc.IMultiPaneComponentConstants.*;
import static org.toxsoft.core.tsgui.valed.api.IValedControlConstants.*;
import static org.toxsoft.core.tslib.av.EAtomicType.*;
import static org.toxsoft.core.tslib.av.impl.AvUtils.*;
import static org.toxsoft.core.tslib.av.metainfo.IAvMetaConstants.*;
import static org.toxsoft.skf.brifge.cfg.s7.gui.l10n.ISkBridgeCfgS7GuiSharedResources.*;

import org.eclipse.swt.widgets.*;
import org.toxsoft.core.tsgui.bricks.ctx.*;
import org.toxsoft.core.tsgui.m5.*;
import org.toxsoft.core.tsgui.m5.gui.mpc.*;
import org.toxsoft.core.tsgui.m5.gui.mpc.impl.*;
import org.toxsoft.core.tsgui.m5.gui.panels.*;
import org.toxsoft.core.tsgui.m5.gui.panels.impl.*;
import org.toxsoft.core.tsgui.m5.model.*;
import org.toxsoft.core.tsgui.m5.model.impl.*;
import org.toxsoft.core.tsgui.valed.api.*;
import org.toxsoft.core.tslib.av.*;
import org.toxsoft.core.tslib.av.impl.*;
import org.toxsoft.core.tslib.bricks.strid.impl.*;
import org.toxsoft.core.tslib.bricks.validator.*;
import org.toxsoft.core.tslib.coll.*;
import org.toxsoft.core.tslib.coll.helpers.*;
import org.toxsoft.core.tslib.coll.impl.*;
import org.toxsoft.core.tslib.utils.*;
import org.toxsoft.core.tslib.utils.errors.*;
import org.toxsoft.core.tslib.utils.logs.impl.*;
import org.toxsoft.skf.bridge.cfg.modbus.gui.panels.*;
import org.toxsoft.skf.bridge.cfg.modbus.gui.type.*;
import org.toxsoft.skf.bridge.cfg.modbus.gui.utils.*;
import org.toxsoft.skf.brifge.cfg.s7.gui.panels.*;
import org.toxsoft.skf.brifge.cfg.s7.gui.type.*;
import org.toxsoft.uskat.core.connection.*;
import org.toxsoft.uskat.core.gui.conn.*;

import ru.toxsoft.l2.thd.opc.*;

/**
 * M5 model realization for {@link GuiS7Tag} entities using for cfg of map S7 tags <-> Gwids
 *
 * @author dima
 */
public class S7NodesForCfgM5Model
    extends M5Model<IAtomicValue> {

  /**
   * Model ID.
   */
  public static final String MODEL_ID = "bridge.cfg.modbus.m5.S7NodesForCfgM5Model"; //$NON-NLS-1$

  /**
   * S7 device
   */
  public static final String FID_S7_DEVICE = "S7.device"; //$NON-NLS-1$

  /**
   * data block nuber
   */
  public static final String FID_DB_NUMBER = "DB.number"; //$NON-NLS-1$

  /**
   * data block offset
   */
  public static final String FID_DB_OFFSET = "DB.offset"; //$NON-NLS-1$

  /**
   * value buffer size
   */
  public static final String FID_VALUE_BUF_SIZE = "value.buf.size"; //$NON-NLS-1$

  /**
   * value type
   */
  public static final String FID_VALUE_TYPE = "value.type"; //$NON-NLS-1$

  /**
   * Attribute {@link GuiS7Tag#getS7Device()}.
   */
  public final M5AttributeFieldDef<IAtomicValue> S7_DEVICE = new M5AttributeFieldDef<>( FID_S7_DEVICE, VALOBJ, //
      TSID_NAME, STR_S7_DEVICE, //
      TSID_DESCRIPTION, STR_S7_DEVICE_D, //
      TSID_KEEPER_ID, GuiS7Device.KEEPER_ID, //
      OPID_EDITOR_FACTORY_NAME, ValedAvValobjS7DeviceEditor.FACTORY_NAME //
  ) {

    @Override
    protected void doInit() {
      setFlags( M5FF_COLUMN );
    }

    protected IAtomicValue doGetFieldValue( IAtomicValue aEntity ) {
      return AvUtils.avValobj( ((GuiS7Tag)aEntity.asValobj()).getS7Device() );
    }

  };

  /**
   * Attribute {@link GuiS7Tag#getDataBlock()}.
   */
  public final M5AttributeFieldDef<IAtomicValue> DB_NUMBER =
      new M5AttributeFieldDef<>( FID_DB_NUMBER, EAtomicType.INTEGER, //
          TSID_NAME, STR_S7NODE_DB_NUMBER, //
          TSID_DESCRIPTION, STR_S7NODE_DB_NUMBER_D, //
          TSID_DEFAULT_VALUE, avInt( 0 ) //
      ) {

        @Override
        protected void doInit() {
          setFlags( M5FF_COLUMN );
        }

        protected IAtomicValue doGetFieldValue( IAtomicValue aEntity ) {
          return avInt( ((GuiS7Tag)aEntity.asValobj()).getDataBlock().getDBNumber() );
        }

      };

  /**
   * Attribute {@link GuiS7Tag#getBufferOffset()}.
   */
  public final M5AttributeFieldDef<IAtomicValue> DB_OFFSET =
      new M5AttributeFieldDef<>( FID_DB_OFFSET, EAtomicType.INTEGER, //
          TSID_NAME, STR_S7NODE_DB_OFFSET, //
          TSID_DESCRIPTION, STR_S7NODE_DB_OFFSET_D, //
          TSID_DEFAULT_VALUE, avInt( 0 ) //
      ) {

        @Override
        protected void doInit() {
          setFlags( M5FF_COLUMN );
        }

        protected IAtomicValue doGetFieldValue( IAtomicValue aEntity ) {
          return avInt( ((GuiS7Tag)aEntity.asValobj()).getBufferOffset() );
        }

      };

  /**
   * Attribute {@link GuiS7Tag#getBufferSize()}.
   */
  public final M5AttributeFieldDef<IAtomicValue> VALUE_BUF_SIZE =
      new M5AttributeFieldDef<>( FID_VALUE_BUF_SIZE, EAtomicType.INTEGER, //
          TSID_NAME, STR_S7NODE_VALUE_BUF_SIZE, //
          TSID_DESCRIPTION, STR_S7NODE_VALUE_BUF_SIZE_D, //
          TSID_DEFAULT_VALUE, avInt( 1 ) //
      ) {

        @Override
        protected void doInit() {
          setFlags( M5FF_COLUMN );
        }

        protected IAtomicValue doGetFieldValue( IAtomicValue aEntity ) {
          return avInt( ((GuiS7Tag)aEntity.asValobj()).getBufferSize() );
        }

      };

  /**
   * Attribute {@link GuiS7Tag#getValueType()}.
   */
  public final M5AttributeFieldDef<IAtomicValue> VALUE_TYPE =
      new M5AttributeFieldDef<>( FID_VALUE_TYPE, EAtomicType.VALOBJ, //
          TSID_NAME, STR_S7NODE_VALUE_TYPE, //
          TSID_DESCRIPTION, STR_S7NODE_VALUE_TYPE_D, //
          TSID_KEEPER_ID, EAtomicType.KEEPER_ID //
      ) {

        @Override
        protected void doInit() {
          setFlags( M5FF_COLUMN );
          setDefaultValue( avValobj( EAtomicType.INTEGER ) );
        }

        protected IAtomicValue doGetFieldValue( IAtomicValue aEntity ) {
          return avValobj( ((GuiS7Tag)aEntity.asValobj()).getValueType() );
        }

      };

  /**
   * Constructor
   *
   * @param aaContext ITsGuiContext - context
   */
  public S7NodesForCfgM5Model( ITsGuiContext aaContext ) {
    super( MODEL_ID, IAtomicValue.class );

    addFieldDefs( S7_DEVICE, DB_NUMBER, DB_OFFSET, VALUE_TYPE );
    // переопределяю только для того чтобы отключить панель фильтра
    setPanelCreator( new M5DefaultPanelCreator<>() {

      protected IM5EntityPanel<IAtomicValue> doCreateEntityEditorPanel( ITsGuiContext aContext,
          IM5LifecycleManager<IAtomicValue> aLifecycleManager ) {
        IMultiPaneComponentConstants.OPDEF_IS_FILTER_PANE.setValue( aContext.params(), AvUtils.AV_FALSE );

        return new M5DefaultEntityControlledPanel<>( aContext, model(), aLifecycleManager, new Controller() );
      }

      protected IM5CollectionPanel<IAtomicValue> doCreateCollViewerPanel( ITsGuiContext aContext,
          IM5ItemsProvider<IAtomicValue> aItemsProvider ) {
        OPDEF_IS_ACTIONS_CRUD.setValue( aContext.params(), AV_FALSE );
        IMultiPaneComponentConstants.OPDEF_IS_FILTER_PANE.setValue( aContext.params(), AvUtils.AV_FALSE );
        MultiPaneComponentModown<IAtomicValue> mpc =
            new MultiPaneComponentModown<>( aContext, model(), aItemsProvider );
        return new M5CollectionPanelMpcModownWrapper<>( mpc, true );
      }

      protected IM5CollectionPanel<IAtomicValue> doCreateCollEditPanel( ITsGuiContext aContext,
          IM5ItemsProvider<IAtomicValue> aItemsProvider, IM5LifecycleManager<IAtomicValue> aLifecycleManager ) {
        IMultiPaneComponentConstants.OPDEF_IS_FILTER_PANE.setValue( aContext.params(), AvUtils.AV_FALSE );
        MultiPaneComponentModown<IAtomicValue> mpc =
            new MultiPaneComponentModown<>( aContext, model(), aItemsProvider, aLifecycleManager );
        return new M5CollectionPanelMpcModownWrapper<>( mpc, false );
      }

    } );

  }

  @Override
  protected IM5LifecycleManager<IAtomicValue> doCreateDefaultLifecycleManager() {
    ISkConnectionSupplier cs = tsContext().get( ISkConnectionSupplier.class );
    ISkConnection conn = cs.defConn();
    return new S7NodesForCfgM5LifecycleManager( this, conn );
  }

  @Override
  protected IM5LifecycleManager<IAtomicValue> doCreateLifecycleManager( Object aMaster ) {
    ISkConnectionSupplier cs = tsContext().get( ISkConnectionSupplier.class );
    ISkConnection conn = cs.defConn();
    return new S7NodesForCfgM5LifecycleManager( this, conn );
  }

  class Controller
      extends M5EntityPanelWithValedsController<IAtomicValue> {

    public Controller() {
    }

    @SuppressWarnings( "unchecked" )
    @Override
    public boolean doProcessEditorValueChange( IValedControl<?> aEditor, IM5FieldDef<IAtomicValue, ?> aFieldDef,
        boolean aEditFinished ) {
      // TODO
      // switch( aFieldDef.id() ) {
      // case FID_REG_TRANSLATOR:
      //
      // // when changing the Gwid then autocomplete name and description
      // ISkRefbookItem item = (ISkRefbookItem)editors().getByKey( FID_REG_TRANSLATOR ).getValue();
      //
      // if( item == null ) {
      // break;
      // }
      //
      // IAtomicValue wordsCountVal = item.attrs().findValue( REG_TRANS_REF_ATTR_WORDS_COUNT );
      //
      // if( wordsCountVal != null && wordsCountVal.isAssigned() ) {
      //
      // IValedControl<IAtomicValue> wordsCountValed =
      // (IValedControl<IAtomicValue>)editors().getByKey( FID_WORDS_COUNT );
      //
      // wordsCountValed.setValue( wordsCountVal );
      // }
      //
      // IAtomicValue requestTypeVal = item.attrs().findValue( REG_TRANS_REF_ATTR_REQ_TYPE );
      //
      // if( requestTypeVal != null && requestTypeVal.isAssigned() ) {
      // try {
      // ERequestType rType = requestTypeVal.asValobj();
      //
      // IValedControl<IAtomicValue> requestTypeValed =
      // (IValedControl<IAtomicValue>)editors().getByKey( FID_REQUEST_TYPE );
      //
      // requestTypeValed.setValue( AvUtils.avFromObj( rType ) );
      // }
      // catch( TsItemNotFoundRtException e ) {
      // LoggerUtils.error( e, "Couldnot find ERequestType with id: %s", requestTypeVal.asString() ); //$NON-NLS-1$
      // // nop
      // }
      // }
      //
      // IAtomicValue valueTypeVal = item.attrs().findValue( REG_TRANS_REF_ATTR_VAL_TYPE );
      //
      // if( valueTypeVal != null && valueTypeVal.isAssigned() ) {
      //
      // try {
      // EAtomicType vType = valueTypeVal.asValobj();
      //
      // IValedControl<IAtomicValue> valueTypeValed =
      // (IValedControl<IAtomicValue>)editors().getByKey( FID_VALUE_TYPE );
      //
      // valueTypeValed.setValue( AvUtils.avFromObj( vType ) );
      // }
      // catch( TsItemNotFoundRtException e ) {
      // LoggerUtils.error( e, "Couldnot find EAtomicType with id: &s", valueTypeVal.asString() ); //$NON-NLS-1$
      // // nop
      // }
      // }
      //
      // IAtomicValue paramsVal = item.attrs().findValue( REG_TRANS_REF_ATTR_PARAMS );
      //
      // if( paramsVal != null && paramsVal.isAssigned() ) {
      //
      // IValedControl<IAtomicValue> paramsValed =
      // (IValedControl<IAtomicValue>)editors().getByKey( FID_PARAMETERS_STR );
      //
      // paramsValed.setValue( paramsVal );
      // }
      //
      // break;
      // default:
      // break;
      // }
      return true;
    }

  }

  static class S7NodesForCfgM5LifecycleManager
      extends M5LifecycleManager<IAtomicValue, ISkConnection> {

    /**
     * Constructor by m5 model and sk-connection as master-object.
     *
     * @param aModel IM5Model - model
     * @param aMaster ISkConnection - sk-connection
     */
    public S7NodesForCfgM5LifecycleManager( IM5Model<IAtomicValue> aModel, ISkConnection aMaster ) {
      super( aModel, true, true, true, false, aMaster );
    }

    /**
     * Subclass may perform validation before instance creation.
     * <p>
     * In base class returns {@link ValidationResult#SUCCESS}, there is no need to call superclass method when
     * overriding.
     *
     * @param aValues {@link IM5Bunch} - field values, never is <code>null</code>
     * @return {@link ValidationResult} - the validation result
     */
    @Override
    protected ValidationResult doBeforeCreate( IM5Bunch<IAtomicValue> aValues ) {
      return ValidationResult.SUCCESS;
    }

    /**
     * If creation is supported subclass must create the entity instance.
     * <p>
     * In base class throws an exception, never call superclass method when overriding.
     *
     * @param aValues {@link IM5Bunch} - field values, never is <code>null</code>
     * @return &lt;IVtReportParam&gt; - created instance
     */
    @Override
    protected IAtomicValue doCreate( IM5Bunch<IAtomicValue> aValues ) {
      return extracted( aValues );
    }

    private static IAtomicValue extracted( IM5Bunch<IAtomicValue> aValues ) {
      GuiS7Device s7Device = ((IAtomicValue)aValues.get( S7NodesForCfgM5Model.FID_S7_DEVICE )).asValobj();
      int dbNumber = ((IAtomicValue)aValues.get( S7NodesForCfgM5Model.FID_DB_NUMBER )).asInt();
      int dbOffset = ((IAtomicValue)aValues.get( S7NodesForCfgM5Model.FID_DB_OFFSET )).asInt();
      int bufSize = ((IAtomicValue)aValues.get( S7NodesForCfgM5Model.FID_VALUE_BUF_SIZE )).asInt();
      EAtomicType valueType = ((IAtomicValue)aValues.get( S7NodesForCfgM5Model.FID_VALUE_TYPE )).asValobj();
      GuiS7DataBlock selDB = null;
      for( GuiS7DataBlock db : s7Device.getDataBlocks() ) {
        if( db.getDBNumber() == dbNumber ) {
          selDB = db;
          break;
        }
      }
      // TODO
      GuiS7Tag s7TagNode = new GuiS7Tag( selDB, EKind.RW, dbOffset, bufSize, valueType );

      return AvUtils.avValobj( s7TagNode );
    }

    /**
     * Subclass may perform validation before existing editing.
     * <p>
     * In base class returns {@link ValidationResult#SUCCESS}, there is no need to call superclass method when
     * overriding.
     *
     * @param aValues {@link IM5Bunch} - field values, never is <code>null</code>
     * @return {@link ValidationResult} - the validation result
     */
    @Override
    protected ValidationResult doBeforeEdit( IM5Bunch<IAtomicValue> aValues ) {
      return ValidationResult.SUCCESS;
    }

    /**
     * If editing is supported subclass must edit the existing entity.
     * <p>
     * In base class throws an exception, never call superclass method when overriding.
     * <p>
     * The old values may be found in the {@link IM5Bunch#originalEntity()} which obviously is not <code>null</code>.
     *
     * @param aValues {@link IM5Bunch} - field values, never is <code>null</code>
     * @return &lt;IVtReportParam&gt; - created instance
     */
    @Override
    protected IAtomicValue doEdit( IM5Bunch<IAtomicValue> aValues ) {
      return extracted( aValues );
    }

    /**
     * Subclass may perform validation before remove existing entity.
     * <p>
     * In base class returns {@link ValidationResult#SUCCESS}, there is no need to call superclass method when
     * overriding.
     *
     * @param aEntity &lt;IVtReportParam&gt; - the entity to be removed, never is <code>null</code>
     * @return {@link ValidationResult} - the validation result
     */
    @Override
    protected ValidationResult doBeforeRemove( IAtomicValue aEntity ) {
      return ValidationResult.SUCCESS;
    }

    /**
     * If removing is supported subclass must remove the existing entity.
     * <p>
     * In base class throws an exception, never call superclass method when overriding.
     *
     * @param aEntity &lt;IVtReportParam&gt; - the entity to be removed, never is <code>null</code>
     */
    @Override
    protected void doRemove( IAtomicValue aEntity ) {
      // nop
    }

    /**
     * If enumeration is supported subclass must return list of entities.
     * <p>
     * In base class returns {@link IList#EMPTY}, there is no need to call superclass method when overriding.
     *
     * @return {@link IList}&lt;IVtReportParam&gt; - list of entities in the scope of maetr object
     */
    @Override
    protected IList<IAtomicValue> doListEntities() {
      return IList.EMPTY;
    }

    /**
     * If enumeration is supported subclass may allow items reordering.
     * <p>
     * In base class returns <code>null</code>, there is no need to call superclass method when overriding.
     * <p>
     * This method is called every time when user asks for {@link IM5ItemsProvider#reorderer()}.
     *
     * @return {@link IListReorderer}&lt;IVtReportParam&gt; - optional {@link IM5ItemsProvider#listItems()} reordering
     *         means
     */
    @Override
    protected IListReorderer<IAtomicValue> doGetItemsReorderer() {
      return null;
    }
  }

}
