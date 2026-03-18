
package controller;
import br.pilhaint.util.PilhaInt;
public class ConverteController {
    public StringBuffer decToBin(int decimal) throws Exception{
        PilhaInt p = new PilhaInt();
        int resto;
        while(decimal > 0){
            resto = decimal % 2;
            decimal = decimal / 2;
            p.push(resto);
        }
        StringBuffer buffer = new StringBuffer();
        
        while(p.pilhavazia() == false){
          String valor = String.valueOf(p.pop());
          buffer.append(valor);
        }
     return buffer;
    }
}
