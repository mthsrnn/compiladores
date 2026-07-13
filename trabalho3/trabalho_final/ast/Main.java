package ast;

import java.util.ArrayList;

public class Main{

	public ArrayList<VarDecl> vars;
	public ArrayList<Comando> coms;
	
	public Main(ArrayList<VarDecl> vars,ArrayList<Comando> coms)
	{
		this.vars = vars;
		this.coms = coms;
	}
	
       public String geraJava() {

        String code = "";

        code += "public static void main(String[] args) {\n Scanner scanner = new Scanner(System.in);\n";
        for (VarDecl v : vars) {
            code += "\t" + v.geraJava();
        }

        code += "\n";

        for (Comando c : coms) {
            code += "\t" + c.geraJava();
        }

        code += "}\n";
        return code;
    }

}
