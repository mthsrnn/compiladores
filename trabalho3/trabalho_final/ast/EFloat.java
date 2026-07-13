package ast;


public class EFloat extends Exp{
	public float value;
	
	
	public EFloat(float value)
	{
	  this.value =  value;
	  
	} 
@Override
public String geraJava() {
    return "(float)" + Float.toString(value);
}
}
