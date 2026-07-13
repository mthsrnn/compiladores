fn main ()
{
   let teste : f32;
   let teste2 : f32;

   teste = read_float();
   teste2 = read_float();

   adriele(teste, teste2);
}

fn adriele (adri: f32, rxdxfx: f32) -> void {
    let adrieleVar : f32;
    let dubois : f32;

    adrieleVar = adri;
    dubois = rxdxfx;

    if (dubois > adrieleVar) {
        while (dubois > adrieleVar) {
            adrieleVar = (adrieleVar + 1);
            println! adrieleVar;
        };
    };
}
