package org.toxsoft.skf.bridge.cfg.s7.gui.panels;

import static org.toxsoft.core.tslib.av.impl.AvUtils.*;
import static org.toxsoft.skf.bridge.cfg.s7.gui.l10n.ISkBridgeCfgS7GuiSharedResources.*;

import org.eclipse.swt.widgets.*;
import org.toxsoft.core.tsgui.bricks.ctx.*;
import org.toxsoft.core.tsgui.bricks.ctx.impl.*;
import org.toxsoft.core.tsgui.dialogs.datarec.*;
import org.toxsoft.core.tsgui.m5.*;
import org.toxsoft.core.tsgui.m5.gui.mpc.*;
import org.toxsoft.core.tsgui.m5.gui.mpc.impl.*;
import org.toxsoft.core.tsgui.m5.gui.panels.*;
import org.toxsoft.core.tsgui.m5.gui.panels.impl.*;
import org.toxsoft.core.tsgui.utils.layout.*;
import org.toxsoft.core.tslib.av.impl.*;
import org.toxsoft.skf.bridge.cfg.s7.gui.km5.*;
import org.toxsoft.skf.bridge.cfg.s7.gui.type.*;
import org.toxsoft.skf.bridge.cfg.s7.gui.utils.*;
import org.toxsoft.uskat.core.connection.*;
import org.toxsoft.uskat.core.gui.conn.*;

/**
 * Panel to browser list of S7 Devices and select one of it .
 *
 * @author dima
 */
public class PanelS7DeviceSelector
    extends AbstractTsDialogPanel<GuiS7Device, ITsGuiContext> {

  private IM5CollectionPanel<GuiS7Device> s7DevicesPanel;

  /**
   * Constructor
   *
   * @param aParent Composite - parent component.
   * @param aEnviroment - enviroment of run.
   */
  protected PanelS7DeviceSelector( Composite aParent, TsDialog<GuiS7Device, ITsGuiContext> aEnviroment ) {
    super( aParent, aEnviroment );
    this.setLayout( new BorderLayout() );

    ISkConnectionSupplier connSup = tsContext().get( ISkConnectionSupplier.class );
    ISkConnection conn = connSup.defConn();

    IM5Domain m5 = conn.scope().get( IM5Domain.class );
    // Model of S7 device
    IM5Model<GuiS7Device> s7DeviceModel = m5.getModel( S7DeviceM5Model.MODEL_ID, GuiS7Device.class );

    ITsGuiContext ctx = new TsGuiContext( tsContext() );
    ctx.params().addAll( tsContext().params() );
    IMultiPaneComponentConstants.OPDEF_IS_DETAILS_PANE.setValue( ctx.params(), AvUtils.AV_TRUE );
    IMultiPaneComponentConstants.OPDEF_DETAILS_PANE_PLACE.setValue( ctx.params(),
        avValobj( EBorderLayoutPlacement.SOUTH ) );
    // не добавляем в панель фильтр
    IMultiPaneComponentConstants.OPDEF_IS_FILTER_PANE.setValue( ctx.params(), AvUtils.AV_FALSE );

    // обнуляем действие по умолчанию на dbl click
    IMultiPaneComponentConstants.OPDEF_DBLCLICK_ACTION_ID.setValue( ctx.params(), AvUtils.AV_STR_EMPTY );
    S7ToS5CfgDocService docService = new S7ToS5CfgDocService( tsContext() );
    S7DeviceM5LifecycleManager lm = new S7DeviceM5LifecycleManager( s7DeviceModel, docService );

    MultiPaneComponentModown<GuiS7Device> componentModown =
        new MultiPaneComponentModown<>( ctx, s7DeviceModel, lm.itemsProvider(), lm );

    s7DevicesPanel = new M5CollectionPanelMpcModownWrapper<>( componentModown, false );
    s7DevicesPanel.createControl( this );
  }

  // ------------------------------------------------------------------------------------
  // Реализация интерфейса
  //

  @Override
  protected void doSetDataRecord( GuiS7Device aInitS7Device ) {
    if( aInitS7Device != null ) {
      s7DevicesPanel.setSelectedItem( aInitS7Device );
    }
  }

  @Override
  protected GuiS7Device doGetDataRecord() {
    return s7DevicesPanel.selectedItem();
  }

  // ------------------------------------------------------------------------------------
  // Статические метод вызова диалога
  //

  /**
   * Вызов диалога для выбора одного произвольного S7 Device
   *
   * @param aTsContext ITsGuiContext - соответствующий контекст
   * @param aInitDev - init S7 Device
   * @return TCPAddress - выбранный S7 Device или <b>null</b> в случае отказа от выбора
   */
  public static GuiS7Device selectS7Device( ITsGuiContext aTsContext, GuiS7Device aInitDev ) {
    ITsDialogInfo cdi = new TsDialogInfo( aTsContext, STR_SELECT_S7_DEVICE, STR_SELECT_S7_DEVICE_D );

    IDialogPanelCreator<GuiS7Device, ITsGuiContext> creator = PanelS7DeviceSelector::new;
    TsDialog<GuiS7Device, ITsGuiContext> d = new TsDialog<>( cdi, aInitDev, aTsContext, creator );
    return d.execData();
  }

}
