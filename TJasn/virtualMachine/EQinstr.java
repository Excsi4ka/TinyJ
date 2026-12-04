package TJasn.virtualMachine;

import static TJasn.virtualMachine.CodeInterpreter.*;

public class EQinstr extends ZeroOperandInstruction {

  void execute ()
  {
    int top = EXPRSTACK[ESP - 1];
    ESP -= 1;
    EXPRSTACK[ESP - 1] = (EXPRSTACK[ESP - 1] == top) ? 1 : 0;
  }

  public EQinstr ()
  {
    super("EQ");
  }
}

