package ast;

import java.util.ArrayList;

public class Fun {
    public String nome;
    public ArrayList<ParamFormalFun> params;
    public String retorno;
    public ArrayList<VarDecl> vars;
    public ArrayList<Comando> body;

    public Fun(
        String nome,
        ArrayList<ParamFormalFun> params,
        String retorno,
        ArrayList<VarDecl> vars,
        ArrayList<Comando> body
    ) {
        this.nome = nome;
        this.params = params;
        this.retorno = retorno;
        this.vars = vars;
        this.body = body;
    }

    public String geraJava() {
        StringBuilder txt = new StringBuilder();

        txt.append("public static ")
           .append(Trad.tipoJava(retorno))
           .append(" ")
           .append(nome)
           .append("(");

        if (params != null) {
            for (int i = 0; i < params.size(); i++) {
                if (i > 0) {
                    txt.append(", ");
                }

                txt.append((params.get(i)).geraJava());
            }
        }

        txt.append(") { \n");

        if (vars != null) {
            for (VarDecl var : vars) {
                txt.append("    ")
                   .append(var.geraJava())
                   .append("\n");
            }
        }

        if (body != null) {
            for (Comando comando : body) {
                txt.append("    ")
                   .append(comando.geraJava())
                   .append("\n");
            }
        }

        txt.append("}");

        return txt.toString();
    }
}
