package ast;


public class EFalse extends Exp{
	
	public EFalse()
	{
	  super();
	  
	} 
 @Override
 public String geraJava() {
    return "false";
}
}
