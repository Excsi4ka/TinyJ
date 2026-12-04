package TJasn.virtualMachine;

import static TJasn.virtualMachine.CodeInterpreter.*;

public class WRITEINTinstr extends ZeroOperandInstruction {

  void execute ()
  {
    //pop from stack and retrieve
    int top = EXPRSTACK[--ESP];
    System.out.print(top);
  }

  public WRITEINTinstr ()
  {
    super("WRITEINT");
  }
}

