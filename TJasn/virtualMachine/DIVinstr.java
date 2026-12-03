package TJasn.virtualMachine;

import static TJasn.virtualMachine.CodeInterpreter.*;

public class DIVinstr extends ZeroOperandInstruction {

  void execute ()
  {
    int top = EXPRSTACK[ESP - 1];
    ESP -= 1;
    EXPRSTACK[ESP - 1] /= top;
  }

  public DIVinstr ()
  {
    super("DIV");
  }
}
