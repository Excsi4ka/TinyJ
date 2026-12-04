package TJasn.virtualMachine;

import static TJasn.virtualMachine.CodeInterpreter.*;
import TJasn.TJ;
import TJasn.virtualMachine.VirtualMachineHaltException;

public class LOADFROMADDRinstr extends ZeroOperandInstruction {

  void execute () throws VirtualMachineHaltException
  {
    int pointer = EXPRSTACK[ESP - 1];
    int value = TJ.data[pointer - POINTERTAG];
    EXPRSTACK[ESP - 1] = value;
  }

  public LOADFROMADDRinstr ()
  {
    super("LOADFROMADDR");
  }
}

