package ast;

public class ParamFormalFun{
   public String type;
   public String var;
   
   public ParamFormalFun(String type,String var){
   	this.type = type;
   	this.var = var;
   }

    public String geraJava() {

        String tipoJava = Trad.tipoJava(this.type);
        return tipoJava + " " + var;
    }
}
