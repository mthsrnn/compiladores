package ast;

import java.util.ArrayList;

public class Prog{
    public Main main;
    public ArrayList<Fun> fun;
    public Prog(Main main, ArrayList<Fun> fun)
    {
        this.main = main;
        this.fun = fun;
    }

public String geraJava() {

    String funs = "";

    if (fun != null) {
        for (Fun f : fun)
            funs += f.geraJava();
    }

    return String.format(
        "import java.util.Scanner;\n\npublic class MyProgram { \n\n%s\n\n%s\n}",
        main.geraJava(),
        funs
    );

}
}

