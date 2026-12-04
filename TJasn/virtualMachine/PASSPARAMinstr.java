package TJasn.virtualMachine;

import static TJasn.virtualMachine.CodeInterpreter.*;
import TJasn.TJ;
import TJasn.virtualMachine.VirtualMachineHaltException;

public class PASSPARAMinstr extends ZeroOperandInstruction {

  void execute () throws VirtualMachineHaltException
  {
    int top = EXPRSTACK[--ESP];
    TJ.data[ASP++ - POINTERTAG] = top;
  }

  public PASSPARAMinstr ()
  {
    super("PASSPARAM");
  }
}

