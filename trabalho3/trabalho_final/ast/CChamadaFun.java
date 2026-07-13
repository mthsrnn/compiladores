package ast;

import java.util.ArrayList;

public class CChamadaFun extends Comando{
	public int linha;
	public String fun;
	public ArrayList<Exp> args;
	
	public CChamadaFun(int linha,String fun, ArrayList<Exp> args)
	{
	  this.linha = linha;
	  this.fun = fun;
	  this.args = args;
	} 
	@Override	
	public String geraJava() {

		String code = fun + "(";

		if (args != null) {

			for (int i = 0; i < args.size(); i++) {

				code += args.get(i).geraJava();

				if (i < args.size() - 1)
					code += ", ";
			}
		}

		code += ");\n";

		return code;
	}
}
