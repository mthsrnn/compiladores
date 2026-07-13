package ast;

public final class Trad {

    private Trad() {
    }

    public static String tipoJava(String tipoMiniRust) {
        if (tipoMiniRust == null) {
            throw new IllegalArgumentException(
                "Tipo MiniRust não pode ser null"
            );
        }

        switch (tipoMiniRust) {
            case "bool":
                return "boolean";

            case "f32":
                return "float";

            case "void":
                return "void";

            default:
                throw new IllegalArgumentException(
                    "Tipo MiniRust desconhecido: " + tipoMiniRust
                );
        }
    }
}