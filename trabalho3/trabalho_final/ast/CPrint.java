package ast;

public class CPrint extends Comando{
	public int linha;
	public Exp exp;
	
	
	public CPrint(int linha,Exp exp)
	{
	  this.linha = linha;
	  this.exp = exp;
	  
	} 

	@Override
	public String geraJava() {
    	return "System.out.println(" + exp.geraJava() + ");\n";
	}
}
