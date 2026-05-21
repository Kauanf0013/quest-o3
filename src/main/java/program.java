public class program {
    public static void main(String[] args) {
        int bateria = 10;
        boolean patineteOcupado = true;
        boolean cronometro = false;

        try{
            //pra verificar a bateria
            if (bateria < 20){
                throw new BateriaFracaException
                        ("deu erro bateriaa fraca");
            }
            if (patineteOcupado){
                throw new VeiculoOcupadoException
                        ("patinete ocupado");
            }
            System.out.println("Patinete destravadoo");

            cronometro = true;
            System.out.println("tempo ta roladnod");
        } catch (BateriaFracaException e){
            System.out.println(e.getMessage());
        } catch (VeiculoOcupadoException e) {
            System.out.println(e.getMessage());
        }
        //pro cornometro iniciar no erro
        if (!cronometro){
            System.out.println("não foi iniciado");
        }
    }
}