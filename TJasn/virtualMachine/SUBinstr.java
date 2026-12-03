package TJasn.virtualMachine;

import static TJasn.virtualMachine.CodeInterpreter.*;
import TJasn.virtualMachine.VirtualMachineHaltException;
import TJasn.TJ;

public class SUBinstr extends ZeroOperandInstruction {

  void execute () throws VirtualMachineHaltException
  {
    int top = EXPRSTACK[ESP - 1];
    ESP -= 1;
    EXPRSTACK[ESP - 1] -= top;
  }

  public SUBinstr ()
  {
    super("SUB");
  }
}

