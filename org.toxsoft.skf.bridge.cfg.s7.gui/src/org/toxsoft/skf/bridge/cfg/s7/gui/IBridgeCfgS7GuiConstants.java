package org.toxsoft.skf.bridge.cfg.s7.gui;

import org.eclipse.e4.core.contexts.*;
import org.toxsoft.core.tsgui.graphics.icons.*;

/**
 * Константы пакета.
 *
 * @author max
 */
@SuppressWarnings( { "javadoc" } )
public interface IBridgeCfgS7GuiConstants {

  //
  // ------------------------------------------------------------------------------------
  // Icons

  String PREFIX_OF_ICON_FIELD_NAME   = "ICONID_";              //$NON-NLS-1$
  String ICONID_S7_LOGO              = "app-S7";               //$NON-NLS-1$
  String ICONID_SHOW_GENERATE_DLMCFG = "generate_file";        //$NON-NLS-1$
  String ICONID_SHOW_GENERATE_DEVCFG = "generate_devcfg_file"; //$NON-NLS-1$

  // TODO
  String ICONID_S7_EDIT = "app-S7"; //$NON-NLS-1$

  /**
   * Constants registration.
   *
   * @param aWinContext {@link IEclipseContext} - windows level context
   */
  static void init( IEclipseContext aWinContext ) {
    ITsIconManager iconManager = aWinContext.get( ITsIconManager.class );
    iconManager.registerStdIconByIds( Activator.PLUGIN_ID, IBridgeCfgS7GuiConstants.class, PREFIX_OF_ICON_FIELD_NAME );
  }
}
