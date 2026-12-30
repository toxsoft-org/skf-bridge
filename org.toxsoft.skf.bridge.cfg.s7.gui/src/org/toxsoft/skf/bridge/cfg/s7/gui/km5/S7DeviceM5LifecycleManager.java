package org.toxsoft.skf.bridge.cfg.s7.gui.km5;

import static org.toxsoft.core.tsgui.m5.IM5Constants.*;
import static org.toxsoft.skf.bridge.cfg.modbus.gui.l10n.ISkBridgeCfgModbusGuiSharedResources.*;

import java.net.*;

import org.toxsoft.core.tsgui.m5.*;
import org.toxsoft.core.tsgui.m5.model.impl.*;
import org.toxsoft.core.tslib.av.*;
import org.toxsoft.core.tslib.av.opset.*;
import org.toxsoft.core.tslib.av.opset.impl.*;
import org.toxsoft.core.tslib.bricks.validator.*;
import org.toxsoft.core.tslib.coll.*;
import org.toxsoft.skf.bridge.cfg.s7.gui.type.*;
import org.toxsoft.skf.bridge.cfg.s7.gui.utils.*;

/**
 * LM for {@link GuiS7Device } entity
 *
 * @author dima
 */
public class S7DeviceM5LifecycleManager
    extends M5LifecycleManager<GuiS7Device, S7ToS5CfgDocService> {

  /**
   * @param aModel - m5 model
   * @param aDocService - service of that functional
   */
  public S7DeviceM5LifecycleManager( IM5Model<GuiS7Device> aModel, S7ToS5CfgDocService aDocService ) {
    super( aModel, true, true, true, true, aDocService );
  }

  @Override
  protected ValidationResult doBeforeCreate( IM5Bunch<GuiS7Device> aValues ) {
    return validateM5Bunch( aValues );
  }

  private static ValidationResult validateM5Bunch( IM5Bunch<GuiS7Device> aValues ) {
    IAtomicValue ipAddressVal = aValues.getAsAv( S7DeviceM5Model.FID_IP_ADDRESS );
    if( ipAddressVal.isAssigned() ) {
      try {
        InetAddress.getByName( ipAddressVal.asString() );
      }
      catch( @SuppressWarnings( "unused" ) UnknownHostException ex ) {
        return ValidationResult.error( MSG_ERR_INVALID_IP_ADDRESS );
      }
    }
    return ValidationResult.SUCCESS;
  }

  @Override
  protected GuiS7Device doCreate( IM5Bunch<GuiS7Device> aValues ) {

    String name = aValues.getAsAv( FID_NAME ).asString();
    IOptionSetEdit deviceOptValues = new OptionSet();
    S7DeviceOptionsUtils.OP_TCP_IP_ADDRESS.setValue( deviceOptValues,
        aValues.getAsAv( S7DeviceM5Model.FID_IP_ADDRESS ) );
    S7DeviceOptionsUtils.OP_RACK.setValue( deviceOptValues, aValues.getAsAv( S7DeviceM5Model.FID_RACK ) );
    S7DeviceOptionsUtils.OP_SLOT.setValue( deviceOptValues, aValues.getAsAv( S7DeviceM5Model.FID_SLOT ) );
    String deviceId = GuiS7Device.generateId( deviceOptValues );
    GuiS7Device device = new GuiS7Device( deviceId, name, deviceOptValues );
    master().saveS7Device( device );
    return device;
  }

  @Override
  protected ValidationResult doBeforeEdit( IM5Bunch<GuiS7Device> aValues ) {
    return validateM5Bunch( aValues );
  }

  @Override
  protected GuiS7Device doEdit( IM5Bunch<GuiS7Device> aValues ) {

    String name = aValues.getAsAv( FID_NAME ).asString();
    IOptionSetEdit deviceOptValues = new OptionSet();
    S7DeviceOptionsUtils.OP_TCP_IP_ADDRESS.setValue( deviceOptValues,
        aValues.getAsAv( S7DeviceM5Model.FID_IP_ADDRESS ) );
    S7DeviceOptionsUtils.OP_RACK.setValue( deviceOptValues, aValues.getAsAv( S7DeviceM5Model.FID_RACK ) );
    S7DeviceOptionsUtils.OP_SLOT.setValue( deviceOptValues, aValues.getAsAv( S7DeviceM5Model.FID_SLOT ) );

    GuiS7Device originalDevice = aValues.originalEntity();

    originalDevice.setName( name );
    originalDevice.setDeviceOptValues( deviceOptValues );

    master().saveS7Device( originalDevice );

    return originalDevice;
  }

  @Override
  protected void doRemove( GuiS7Device aEntity ) {
    master().removeS7Device( aEntity );
  }

  @Override
  protected IList<GuiS7Device> doListEntities() {
    return master().getS7Devices();
  }
}
