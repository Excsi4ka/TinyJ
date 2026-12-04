package TJasn.virtualMachine;

import static TJasn.virtualMachine.CodeInterpreter.*;

public class NOTinstr extends ZeroOperandInstruction {

  void execute ()
  {
    int val = EXPRSTACK[ESP - 1] == 1 ? 0 : 1;
    EXPRSTACK[ESP - 1] = val;
  }

  public NOTinstr ()
  {
    super("NOT");
  }
}
