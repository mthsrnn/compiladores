import java.util.Scanner;

public class MyProgram { 

public static void main(String[] args) {
 Scanner scanner = new Scanner(System.in);
	boolean bebe;
	boolean fuma;
	boolean cheira;
	float idade;

	bebe = true;
	fuma = false;
	cheira = true;
	idade = scanner.nextFloat();
	if ((morre(bebe, fuma, cheira, idade) == true)) {
System.out.println((float)1.0);
}
}


public static boolean morre(boolean bebe, boolean fuma, boolean cheira, float idade) { 
    if ((((bebe && fuma) && cheira) == true)) {
return true;
}

    if (((((fuma || bebe) || cheira) && (idade > (float)70.0)) == true)) {
return true;
}

    return false;

}
}