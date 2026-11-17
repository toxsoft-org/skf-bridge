package org.toxsoft.skf.brifge.cfg.s7.gui.panels;

import static org.toxsoft.core.tsgui.valed.api.IValedControlConstants.*;
import static org.toxsoft.core.tslib.av.impl.AvUtils.*;

import org.toxsoft.core.tsgui.bricks.ctx.*;
import org.toxsoft.core.tsgui.valed.api.*;
import org.toxsoft.core.tsgui.valed.controls.helpers.*;
import org.toxsoft.core.tsgui.valed.impl.*;
import org.toxsoft.core.tslib.bricks.validator.*;
import org.toxsoft.core.tslib.utils.*;
import org.toxsoft.core.tslib.utils.errors.*;
import org.toxsoft.skf.brifge.cfg.s7.gui.type.*;

/**
 * Allows to select {@link GuiS7Device}.
 *
 * @author dima
 */
public class ValedS7DeviceEditor
    extends AbstractValedTextAndButton<GuiS7Device> {

  /**
   * The factory name.
   */
  public static final String FACTORY_NAME = VALED_EDNAME_PREFIX + ".S7DeviceEditor"; //$NON-NLS-1$

  /**
   * selected value
   */
  private GuiS7Device value = GuiS7Device.DEFAULT_DEVICE;

  /**
   * The factory class.
   *
   * @author dima
   */
  static class Factory
      extends AbstractValedControlFactory {

    protected Factory() {
      super( FACTORY_NAME );
    }

    @SuppressWarnings( "unchecked" )
    @Override
    protected IValedControl<GuiS7Device> doCreateEditor( ITsGuiContext aContext ) {
      AbstractValedControl<GuiS7Device, ?> e = new ValedS7DeviceEditor( aContext );
      return e;
    }

  }

  /**
   * The factory singleton.
   */
  public static final AbstractValedControlFactory FACTORY = new Factory();

  /**
   * Constructor for subclasses.
   *
   * @param aContext {@link ITsGuiContext} - the valed context
   * @throws TsNullArgumentRtException аргумент = null
   */
  public ValedS7DeviceEditor( ITsGuiContext aContext ) {
    super( aContext );
    setParamIfNull( OPDEF_IS_WIDTH_FIXED, AV_FALSE );
    setParamIfNull( OPDEF_IS_HEIGHT_FIXED, AV_TRUE );
    setParamIfNull( OPDEF_VERTICAL_SPAN, AV_1 );
  }

  @Override
  protected boolean doProcessButtonPress() {
    // create and dispaly GuiS7Device selector
    GuiS7Device s7Device =
        PanelS7DeviceSelector.selectS7Device( tsContext(), canGetValue().isOk() ? getValue() : null );

    if( s7Device != null ) {
      doSetUnvalidatedValue( s7Device );
      value = s7Device;
      return true;
    }
    return false;
  }

  @Override
  public ValidationResult canGetValue() {
    return ValidationResult.SUCCESS;
  }

  @Override
  protected void doUpdateTextControl() {
    // nop
  }

  @Override
  protected GuiS7Device doGetUnvalidatedValue() {
    return value;
  }

  @Override
  protected void doDoSetUnvalidatedValue( GuiS7Device aValue ) {
    String txt = TsLibUtils.EMPTY_STRING;
    if( aValue != null ) {
      txt = aValue.toString();
      value = aValue;
    }
    getTextControl().setText( txt );
  }

}
