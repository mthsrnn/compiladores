package ast;

public class VarDecl{
   public String type;
   public String var;
   
   public VarDecl(String type,String var){
   	this.type = type;
   	this.var = var;
   }

   public String geraJava() {

    String tipoJava = type;

    if (type.equals("i32"))
        tipoJava = "int";
    else if (type.equals("f32"))
        tipoJava = "float";
    else if (type.equals("bool"))
        tipoJava = "boolean";

    return tipoJava + " " + var + ";\n";
}
}
