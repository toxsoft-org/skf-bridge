package org.toxsoft.skf.brifge.cfg.s7.gui.km5;

import static org.toxsoft.core.tsgui.m5.IM5Constants.*;
import static org.toxsoft.core.tslib.av.impl.AvUtils.*;
import static org.toxsoft.core.tslib.av.metainfo.IAvMetaConstants.*;
import static org.toxsoft.skf.bridge.cfg.modbus.gui.l10n.ISkBridgeCfgModbusGuiSharedResources.*;
import static org.toxsoft.skf.brifge.cfg.s7.gui.l10n.ISkBridgeCfgS7GuiSharedResources.*;

import java.io.*;

import org.toxsoft.core.tsgui.m5.model.impl.*;
import org.toxsoft.core.tsgui.m5.std.fields.*;
import org.toxsoft.core.tsgui.rcp.valed.*;
import org.toxsoft.core.tslib.av.*;

/**
 * M5 model realization for {@link S7ToS5CfgDoc} entities.
 *
 * @author dima
 */
public class S7ToS5CfgDocM5Model
    extends M5Model<S7ToS5CfgDoc> {

  /**
   * Model ID.
   */
  public static final String MODEL_ID = "bridge.cfg.s7.m5.S7ToS5CfgDocM5Model"; //$NON-NLS-1$

  /**
   * Field {@link S7ToS5CfgDoc#id()}
   */
  public static final M5AttributeFieldDef<S7ToS5CfgDoc> ID = new M5StdFieldDefId<>();

  /**
   * Field {@link S7ToS5CfgDoc#nmName()}
   */
  public static final M5AttributeFieldDef<S7ToS5CfgDoc> NAME = new M5StdFieldDefName<>();

  /**
   * Field {@link S7ToS5CfgDoc#description()}
   */
  public static final M5AttributeFieldDef<S7ToS5CfgDoc> DESCRIPTION = new M5StdFieldDefDescription<>();

  /**
   * Path to l2 dir
   */
  public static final String FID_PATH_TO_L2 = "path.to.l2"; //$NON-NLS-1$

  /**
   * Cfg file name (without extension)
   */
  public static final String FID_CFG_FILE_NAME = "cfg.file.name"; //$NON-NLS-1$

  /**
   * Device IP
   */
  public static final String FID_DEVICE_IP = "device.ip"; //$NON-NLS-1$

  /**
   * Device rack
   */
  public static final String FID_RACK = "device.rack"; //$NON-NLS-1$

  /**
   * Device slot
   */
  public static final String FID_SLOT = "device.slot"; //$NON-NLS-1$

  /**
   * Attribute {@link S7ToS5CfgDoc#getL2Path() } path to l2 dir
   */
  public static final M5AttributeFieldDef<S7ToS5CfgDoc> PATH_TO_L2 =
      new M5AttributeFieldDef<>( FID_PATH_TO_L2, IValedFileConstants.DT_DIRECTORY_FILE, //
          TSID_NAME, STR_BRIDGE_CFG_FILE_DIR, //
          TSID_DESCRIPTION, STR_BRIDGE_CFG_FILE_DIR_D //
      ) {

        @Override
        protected void doInit() {
          setFlags( M5FF_DETAIL );
        }

        protected IAtomicValue doGetFieldValue( S7ToS5CfgDoc aEntity ) {
          return avValobj( aEntity.getL2Path() );
        }

      };

  /**
   * Attribute {@link S7ToS5CfgDoc#getCfgFilesPrefix() } file name without extension
   */
  public static final M5AttributeFieldDef<S7ToS5CfgDoc> CFG_FILE_NAME =
      new M5AttributeFieldDef<>( FID_CFG_FILE_NAME, EAtomicType.STRING, //
          TSID_NAME, STR_BRIDGE_CFG_FILE_BARE_NAME, //
          TSID_DESCRIPTION, STR_BRIDGE_CFG_FILE_BARE_NAME_D, //
          TSID_DEFAULT_VALUE, avStr( "s7" ) //$NON-NLS-1$
      ) {

        @Override
        protected void doInit() {
          setFlags( M5FF_COLUMN );
        }

        protected IAtomicValue doGetFieldValue( S7ToS5CfgDoc aEntity ) {
          return avStr( aEntity.getCfgFilesPrefix() );
        }

      };

  /**
   * Attribute {@link S7ToS5CfgDoc#getIP_address() } device IP
   */
  public static final M5AttributeFieldDef<S7ToS5CfgDoc> DEVICE_IP =
      new M5AttributeFieldDef<>( FID_DEVICE_IP, EAtomicType.STRING, //
          TSID_NAME, STR_S7DEV_IP_ADDR, //
          TSID_DESCRIPTION, STR_S7DEV_IP_ADDR_D, //
          TSID_DEFAULT_VALUE, avStr( "192.168.12.39" ) //$NON-NLS-1$
      ) {

        @Override
        protected void doInit() {
          setFlags( M5FF_DETAIL );
        }

        protected IAtomicValue doGetFieldValue( S7ToS5CfgDoc aEntity ) {
          return avStr( aEntity.getIP_address() );
        }

      };

  /**
   * Attribute {@link S7ToS5CfgDoc#getIP_address() } device rack
   */
  public static final M5AttributeFieldDef<S7ToS5CfgDoc> DEVICE_RACK =
      new M5AttributeFieldDef<>( FID_RACK, EAtomicType.INTEGER, //
          TSID_NAME, STR_S7DEV_RACK, //
          TSID_DESCRIPTION, STR_S7DEV_RACK_D, //
          TSID_DEFAULT_VALUE, avInt( 0 ) //
      ) {

        @Override
        protected void doInit() {
          setFlags( M5FF_DETAIL );
        }

        protected IAtomicValue doGetFieldValue( S7ToS5CfgDoc aEntity ) {
          return avInt( aEntity.getRack() );
        }

      };

  /**
   * Attribute {@link S7ToS5CfgDoc#getIP_address() } device slot
   */
  public static final M5AttributeFieldDef<S7ToS5CfgDoc> DEVICE_SLOT =
      new M5AttributeFieldDef<>( FID_SLOT, EAtomicType.INTEGER, //
          TSID_NAME, STR_S7DEV_SLOT, //
          TSID_DESCRIPTION, STR_S7DEV_SLOT_D, //
          TSID_DEFAULT_VALUE, avInt( 1 ) //
      ) {

        @Override
        protected void doInit() {
          setFlags( M5FF_DETAIL );
        }

        protected IAtomicValue doGetFieldValue( S7ToS5CfgDoc aEntity ) {
          return avInt( aEntity.getSlot() );
        }

      };

  /**
   * Constructor.
   */
  public S7ToS5CfgDocM5Model() {
    super( MODEL_ID, S7ToS5CfgDoc.class );
    // прячем никому не нужный ID
    ID.setFlags( M5FF_HIDDEN | M5FF_INVARIANT );
    addFieldDefs( ID, NAME, PATH_TO_L2, CFG_FILE_NAME, DESCRIPTION, DEVICE_IP, DEVICE_RACK, DEVICE_SLOT );
  }
}
