
void main() {

    // Contador
    IO.println("Contador");
    Counter contador = new Counter(3);
    for (int i = 0; i < 5; i++) {
        contador.increment();
        contador.print();
    }

    for (int i = 0; i < 5; i++) {
        contador.decrement();
        contador.print();
    }


    // Calculadora
    IO.println("Calculadora");
    Calculator calculadora = new Calculator();

    while(true) {
        calculadora.print();

        String input = IO.readln("> ");
        char command = input.charAt(0);

        // verifica se o comando é válido
        if (command != 's' && command != 'c'  && command != '-'  && command != '+' && command != '*' && command != '/' &&  command != 'u'){
            IO.println("Operação inválida! (s, c, u, -, + , *, /)");
            continue;
        } else if (command == 's') { // comando para sair da calculadora
            break;
        } else if (command == 'c') { // zeroize
            calculadora.zeroize();
            continue;
        } else if (command == 'u') {
            calculadora.undo();
            continue;
        }

        double value = 0.0;

        try {
            value = Double.parseDouble(input.substring(1)); // se após o comando não for convertível para double ignora e recomeça
        } catch (NumberFormatException e) {
            IO.println("Valor inválido!");
            continue;
        }

        if(command == '-') {
            calculadora.subtract(value);
            continue;
        }

        if (command == '+') {
            calculadora.add(value);
            continue;
        }

        if (command == '/') {
            calculadora.divide(value);
            continue;
        }

        calculadora.multiply(value);
    }
}
