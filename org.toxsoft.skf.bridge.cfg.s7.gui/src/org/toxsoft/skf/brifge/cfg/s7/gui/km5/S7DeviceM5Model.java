package org.toxsoft.skf.brifge.cfg.s7.gui.km5;

import static org.toxsoft.core.tsgui.m5.IM5Constants.*;
import static org.toxsoft.core.tsgui.valed.api.IValedControlConstants.*;
import static org.toxsoft.core.tslib.av.impl.AvUtils.*;
import static org.toxsoft.core.tslib.av.metainfo.IAvMetaConstants.*;
import static org.toxsoft.skf.brifge.cfg.s7.gui.l10n.ISkBridgeCfgS7GuiSharedResources.*;

import org.toxsoft.core.tsgui.bricks.ctx.*;
import org.toxsoft.core.tsgui.m5.*;
import org.toxsoft.core.tsgui.m5.gui.mpc.*;
import org.toxsoft.core.tsgui.m5.gui.panels.*;
import org.toxsoft.core.tsgui.m5.gui.panels.impl.*;
import org.toxsoft.core.tsgui.m5.model.*;
import org.toxsoft.core.tsgui.m5.model.impl.*;
import org.toxsoft.core.tsgui.m5.std.fields.*;
import org.toxsoft.core.tsgui.valed.api.*;
import org.toxsoft.core.tsgui.valed.controls.av.*;
import org.toxsoft.core.tsgui.valed.controls.basic.*;
import org.toxsoft.core.tslib.av.*;
import org.toxsoft.core.tslib.av.impl.*;
import org.toxsoft.core.tslib.av.metainfo.*;
import org.toxsoft.core.tslib.av.opset.*;
import org.toxsoft.core.tslib.coll.*;
import org.toxsoft.core.tslib.utils.*;
import org.toxsoft.skf.bridge.cfg.modbus.gui.type.*;
import org.toxsoft.skf.bridge.cfg.modbus.gui.utils.*;
import org.toxsoft.skf.brifge.cfg.s7.gui.type.*;
import org.toxsoft.skf.brifge.cfg.s7.gui.utils.*;

/**
 * M5 model realization for {@link GuiS7Device} entities.
 *
 * @author dima
 */
public class S7DeviceM5Model
    extends M5Model<GuiS7Device> {

  /**
   * Model ID.
   */
  public static final String MODEL_ID = "org.toxsoft.skf.bridge.cfg.s7.gui.km5.S7Device"; //$NON-NLS-1$

  /**
   * Field {@link GuiS7Device#id()}
   */
  public static final M5AttributeFieldDef<GuiS7Device> ID = new M5StdFieldDefId<>();

  /**
   * Attribute {@link GuiS7Device#nmName() } string name
   */
  public M5AttributeFieldDef<GuiS7Device> NAME = new M5AttributeFieldDef<>( FID_NAME, EAtomicType.STRING, //
      TSID_NAME, STR_S7DEV_NAME, //
      TSID_DESCRIPTION, STR_S7DEV_NAME_D, //
      OPID_EDITOR_FACTORY_NAME, ValedAvStringText.FACTORY_NAME //
  ) {

    @Override
    protected void doInit() {
      setFlags( M5FF_COLUMN );
    }

    protected IAtomicValue doGetFieldValue( GuiS7Device aEntity ) {
      return avStr( aEntity.nmName() );
    }

  };

  /**
   * IP address
   */
  public static final String FID_IP_ADDRESS = "IP.address"; //$NON-NLS-1$

  /**
   * Attribute {@link GuiS7Device#getIP() } IP address
   */
  public M5AttributeFieldDef<GuiS7Device> IP_ADDRESS = new M5AttributeFieldDef<>( FID_IP_ADDRESS, EAtomicType.STRING, //
      TSID_NAME, STR_S7DEV_IP_ADDR, //
      TSID_DESCRIPTION, STR_S7DEV_IP_ADDR_D, //
      M5_OPDEF_FLAGS, avInt( M5FF_COLUMN ), //
      TSID_DEFAULT_VALUE, AvUtils.avStr( "192.168.1.1" ) //
  ) {

    protected IAtomicValue doGetFieldValue( GuiS7Device aEntity ) {
      return avStr( aEntity.getIP() );
    }

  };

  /**
   * S7 device rack
   */
  public static final String FID_RACK = "rack"; //$NON-NLS-1$

  /**
   * Attribute {@link GuiS7Device#getRack() } devices rack
   */
  public M5AttributeFieldDef<GuiS7Device> RACK = new M5AttributeFieldDef<>( FID_RACK, EAtomicType.INTEGER, //
      TSID_NAME, STR_S7DEV_RACK, //
      TSID_DESCRIPTION, STR_S7DEV_RACK_D, //
      M5_OPDEF_FLAGS, avInt( M5FF_COLUMN ), //
      TSID_DEFAULT_VALUE, AvUtils.avInt( 0 ) //
  ) {

    protected IAtomicValue doGetFieldValue( GuiS7Device aEntity ) {
      return avInt( aEntity.getRack() );
    }

  };

  /**
   * S7 device slot
   */
  public static final String FID_SLOT = "slot"; //$NON-NLS-1$

  /**
   * Attribute {@link GuiS7Device#getSlot() } devices slot
   */
  public M5AttributeFieldDef<GuiS7Device> SLOT = new M5AttributeFieldDef<>( FID_SLOT, EAtomicType.INTEGER, //
      TSID_NAME, STR_S7DEV_SLOT, //
      TSID_DESCRIPTION, STR_S7DEV_SLOT_D, //
      M5_OPDEF_FLAGS, avInt( M5FF_COLUMN ), //
      TSID_DEFAULT_VALUE, AvUtils.avInt( 2 ) //
  ) {

    protected IAtomicValue doGetFieldValue( GuiS7Device aEntity ) {
      return avInt( aEntity.getSlot() );
    }

  };

  /**
   * Constructor.
   */
  public S7DeviceM5Model() {
    super( MODEL_ID, GuiS7Device.class );
    ID.setFlags( M5FF_HIDDEN | M5FF_INVARIANT );
    addFieldDefs( ID, NAME, IP_ADDRESS, RACK, SLOT );
  }

  @Override
  protected IM5LifecycleManager<GuiS7Device> doCreateDefaultLifecycleManager() {
    S7ToS5CfgDocService docService = new S7ToS5CfgDocService( tsContext() );
    return new S7DeviceM5LifecycleManager( this, docService );
  }

}
