package TJasn.virtualMachine;

import static TJasn.virtualMachine.CodeInterpreter.*;
import TJasn.TJ;
import TJasn.virtualMachine.VirtualMachineHaltException;

public class SAVETOADDRinstr extends ZeroOperandInstruction {

  void execute () throws VirtualMachineHaltException
  {
     int pointer = EXPRSTACK[ESP - 2];
     int value = EXPRSTACK[ESP - 1];
     TJ.data[pointer - POINTERTAG] = value;
     ESP -= 2;
  }

  public SAVETOADDRinstr ()
  {
    super("SAVETOADDR");
  }
}

