package TJasn.virtualMachine;

import static TJasn.virtualMachine.CodeInterpreter.*;

public class LTinstr extends ZeroOperandInstruction {

  void execute ()
  {
    int top = EXPRSTACK[ESP - 1];
    ESP -= 1;
    EXPRSTACK[ESP - 1] = (EXPRSTACK[ESP - 1] < top) ? 1 : 0;
  }

  public LTinstr ()
  {
    super("LT");
  }
}
