fn main ()
{
   let bebe: bool;
   let fuma: bool;
   let cheira: bool;
   let idade: f32;

   bebe = true;
   fuma = false;
   cheira = true;
   idade = read_float();

   if ( morre(bebe, fuma, cheira, idade) == true ) { println! 1.0; };
}

fn morre(bebe: bool, fuma: bool, cheira: bool, idade: f32) -> bool {
    if (((bebe && fuma) && cheira) == true) { return true; };
    if ((( (fuma || bebe) || cheira) && (idade > 70.0) ) == true) { return true; };
    return false;
}
