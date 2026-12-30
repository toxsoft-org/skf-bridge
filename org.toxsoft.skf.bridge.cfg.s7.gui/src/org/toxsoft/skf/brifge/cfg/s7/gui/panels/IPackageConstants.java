package org.toxsoft.skf.brifge.cfg.s7.gui.panels;

import static org.toxsoft.core.tsgui.graphics.icons.ITsStdIconIds.*;
import static org.toxsoft.skf.brifge.cfg.s7.gui.IBridgeCfgS7GuiConstants.*;
import static org.toxsoft.skf.brifge.cfg.s7.gui.l10n.ISkBridgeCfgS7GuiSharedResources.*;
import static org.toxsoft.skf.bridge.cfg.opcua.gui.panels.ISkResources.*;
import static org.toxsoft.uskat.core.ISkHardConstants.*;

import org.toxsoft.core.tsgui.bricks.actions.*;
import org.toxsoft.skf.brifge.cfg.s7.gui.l10n.*;

/**
 * Package internal constants.
 *
 * @author hazard157
 */
interface IPackageConstants {

  String ACTID_EDIT_UNITS        = SK_ID + ".act.EditUnits";         //$NON-NLS-1$
  String ACTID_FILTER_BY_ADDRESS = SK_ID + ".act.filter_by_address"; //$NON-NLS-1$

  String ACTID_CREATE_FROM_FILE     = SK_ID + ".act.bridge.cfg.s7.create.from.file"; //$NON-NLS-1$
  String ACTID_SAVE_DOC             = SK_ID + ".act.save_doc";                       //$NON-NLS-1$
  String ACTID_GENERATE_DLMCFG_FILE = SK_ID + ".act.generate.file.dlmcfg";           //$NON-NLS-1$
  String ACTID_GENERATE_DEVCFG_FILE = SK_ID + ".act.generate.file.devcfg";           //$NON-NLS-1$

  TsActionDef ACDEF_EDIT_UNITS =
      TsActionDef.ofPush2( ACTID_EDIT_UNITS, STR_N_EDIT_CONFIG_SET, STR_D_EDIT_CONFIG_SET, ICONID_S7_EDIT );

  TsActionDef ACDEF_FILTER_BY_ADDRESS = TsActionDef.ofCheck2( ACTID_FILTER_BY_ADDRESS, STR_ACT_FILTER_BY_ADDRESS,
      STR_ACT_FILTER_BY_ADDRESS_D, ICONID_VIEW_FILTER );

  TsActionDef ACDEF_SAVE_DOC =
      TsActionDef.ofPush2( ACTID_SAVE_DOC, STR_N_SAVE_CONFIG, STR_D_SAVE_CONFIG, ICONID_DOCUMENT_SAVE );

  TsActionDef ACDEF_CREATE_FROM_FILE = TsActionDef.ofPush2( ACTID_CREATE_FROM_FILE, STR_CREATE_FROM_FILE,
      STR_CREATE_FROM_FILE_D, ICONID_DOCUMENT_IMPORT );

  TsActionDef ACDEF_GENERATE_DLMCFG_FILE =
      TsActionDef.ofPush2( ACTID_GENERATE_DLMCFG_FILE, ISkBridgeCfgS7GuiSharedResources.STR_N_GENERATE_DLMCFG,
          ISkBridgeCfgS7GuiSharedResources.STR_D_GENERATE_DLMCFG, ICONID_SHOW_GENERATE_DLMCFG );

  TsActionDef ACDEF_GENERATE_DEVCFG_FILE = TsActionDef.ofPush2( ACTID_GENERATE_DEVCFG_FILE, STR_N_GENERATE_DEVCFG,
      STR_D_GENERATE_DEVCFG, ICONID_SHOW_GENERATE_DEVCFG );

}
