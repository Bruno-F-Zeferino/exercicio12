



    import javax.swing.JOptionPane;
public class Principal {

    public static void main(String[] args) {
    int num1;
    int num2;
    num1 = Integer.parseInt(JOptionPane.showInputDialog("Insira um número inteiro : "));
    num2 = Integer.parseInt(JOptionPane.showInputDialog("insira um numero inteiro : "));
        if((num1>num2)){
            JOptionPane.showMessageDialog(null, "o maior numero e :" + num1);
        }else{
            if((num1<num2)){
                JOptionPane.showMessageDialog(null, "o maior numero e :" + num2);
            }else{
                JOptionPane.showMessageDialog(null, "os dois numeros sao iguais");
            }
        }
        }
    }

