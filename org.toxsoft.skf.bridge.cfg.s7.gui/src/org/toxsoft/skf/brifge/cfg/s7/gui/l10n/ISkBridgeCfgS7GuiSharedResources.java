package org.toxsoft.skf.brifge.cfg.s7.gui.l10n;

import org.toxsoft.skf.bridge.cfg.opcua.gui.panels.*;

/**
 * Localizable resources.
 *
 * @author dima
 */
@SuppressWarnings( "javadoc" )
public interface ISkBridgeCfgS7GuiSharedResources {

  /**
   * {@link S7DeviceM5Model}
   */
  String STR_S7DEV_NAME      = "S7 устройство";
  String STR_S7DEV_NAME_D    = "Название S7 устройства";
  String STR_S7DEV_IP_ADDR   = "IP адрес";
  String STR_S7DEV_IP_ADDR_D = "IP адрес устройства SIMATIC S7";
  String STR_S7DEV_RACK      = "стойка";
  String STR_S7DEV_RACK_D    = "стойка устройства SIMATIC S7";
  String STR_S7DEV_SLOT      = "слот";
  String STR_S7DEV_SLOT_D    = "слот устройства SIMATIC S7";

  /**
   * {@link PanelS7DeviceSelector}
   */
  String STR_SELECT_S7_DEVICE   = "Выбор S7 устройство";
  String STR_SELECT_S7_DEVICE_D = "Выберите в списке  S7 SIMATIC устройств и нажмите Ok";

  /**
   * {@link S7NodesForCfgM5Model}
   */
  String STR_S7_DEVICE               = "S7 device";
  String STR_S7_DEVICE_D             = "SIMATIC S7 device";
  String STR_S7NODE_DB_NUMBER        = "DB number";
  String STR_S7NODE_DB_NUMBER_D      = "Number of Data Block";
  String STR_S7NODE_DB_OFFSET        = "DB offset";
  String STR_S7NODE_DB_OFFSET_D      = "Offset in buffer of Data Block";
  String STR_S7NODE_VALUE_BUF_SIZE   = "value's buf size";
  String STR_S7NODE_VALUE_BUF_SIZE_D = "Value's buffer size";
  String STR_S7NODE_VALUE_TYPE       = "type of value";
  String STR_S7NODE_VALUE_TYPE_D     = "Type of value";

  /**
   * {@link IPackageConstants}
   */
  String STR_CREATE_FROM_FILE        = "create from *.ods";
  String STR_CREATE_FROM_FILE_D      = "Create configuration from *.ods file";
  String STR_ACT_FILTER_BY_ADDRESS   = "filter by IP";
  String STR_ACT_FILTER_BY_ADDRESS_D = "Filter list of items bi IP address";
  String STR_N_GENERATE_DLMCFG       = "generate *.dLmcfg";
  String STR_D_GENERATE_DLMCFG       = "Generate *.dlmcfg file configuration";
  String STR_N_GENERATE_DEVCFG       = "generate *.dEvcfg";
  String STR_D_GENERATE_DEVCFG       = "Generate *.devcfg file configuration";

  String STR_TAB_DATA_BINDINGS   = "S7 tag <-> Gwid";
  String STR_TAB_DATA_BINDINGS_D = "logical link S7 tag to USkat Gwid";
  String STR_TAB_S7_DEVICES      = "S7 devices";
  String STR_TAB_S7_DEVICES_D    = "Simatic S7 devices to communicate with";

  /**
   * {@link S7ToS5CfgDocEditorPanel}
   */
  String STR_SELECT_MULTI_COPY_DEST_SKID   = "Select destination S7 device";
  String STR_SELECT_MULTI_COPY_DEST_SKID_D = "Select S7 device as a destination for multi-item copying";
  String FMT_FILTERED_DEVICE_ADDRESS       = "By IP address: %s";
  String FMT_FILTERED_DEVICE_ADDRESS_D     =
      "The list displays data bindings that are supplied from the address '%s' only";
  String FMT_STR_FILE_GENERATION_SUCCESS   = "File generation success.\n Path to file: %s";
  String FMT_STR_FILE_GENERATION_FAIL      = "File generation success.\n Path to file: %s";

}
