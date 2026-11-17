package org.toxsoft.skf.brifge.cfg.s7.gui.km5;

import org.toxsoft.core.tslib.bricks.filter.*;
import org.toxsoft.core.tslib.coll.*;
import org.toxsoft.skf.bridge.cfg.modbus.gui.type.*;
import org.toxsoft.skf.bridge.cfg.opcua.gui.km5.*;
import org.toxsoft.skf.bridge.cfg.opcua.gui.utils.*;
import org.toxsoft.skf.brifge.cfg.s7.gui.type.*;

/**
 * Filter list of {@link OpcToS5DataCfgUnit} by S7 Device connection options.
 *
 * @author dima
 */
public class FilterByS7Device
    implements ITsFilter<OpcToS5DataCfgUnit> {

  private final String s7ConnectionId;

  /**
   * Construct filter by S7 Device
   *
   * @param aS7Device - Modbus Device {@link ModbusDevice}
   */
  public FilterByS7Device( GuiS7Device aS7Device ) {
    s7ConnectionId = aS7Device.getDeviceS7ConnectionId();
  }

  @Override
  public boolean accept( OpcToS5DataCfgUnit aUnit ) {
    // get S7 device
    IList<ModbusNode> nodes = OpcUaUtils.convertToNodesList( aUnit.getDataNodes2() );
    if( nodes.isEmpty() ) {
      return false;
    }
    ModbusNode firstNode = nodes.first();
    ModbusDevice modbusDevice = firstNode.getModbusDevice();
    String connectionId = modbusDevice.getDeviceId();
    return s7ConnectionId.equals( connectionId );
  }

}
