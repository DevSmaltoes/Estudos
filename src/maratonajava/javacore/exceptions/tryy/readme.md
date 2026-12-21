## EXCEPTIOS

Quando ocorre um erro em Java, ele para toda a execução do projeto, o que em sistemas corporativos grandes, ou projetos que utilizam a memória do jvm, pode não ser muito legal, para isso, existe as exceções.

## TRY CATCH FINALLY

1) TRY: faz aquele comando
2) catch (tipo de erro): caso ocorra um erro compatível ao passado, ele executa aquele comando
3) FINALLY: sempre executa no final. (opcional)

## VERIFICADAS --- CHECKED

São exceções que você precisa tratar, por vários fatores externos (falta de permissão, etc.), como o IOException. Ele é um `throws`.

## INVERIFICADAS --- UNCHECKED

São exceções que o compilador não obriga você a tratar ou declarar. São subclasses de RuntimeException; frequentemente indicam argumentos inválidos ou erros de lógica

## THROW

Ele cria e lança uma exception, útil para tratamento de erros.

## THROWS

Ele não trata aquele problema, ele faz com que quem esteja o chamando, trate o erro

## MÚLTIPLOS CHATCHS

podemos fazer a verificação de vários erros com múltiplos catchs, como um if else

# REGRAS PARA MÚLTIPLOS CHATCHS

Classes mais genéricas devem ser as últimas, enquanto as classes mais especificas devem vir primeiro.

# EXCEPTIONS DE HERANÇAS DIFERENTES

Caso seus catchs tratem exceptions de linhas de herança diferentes (ex: IllegalAccessError e IOException) você pode usar em um catch o operador | (ou) que faz a verificação do tipo certo

## TRY WITH RESOURCES

Quando estamos trabalhando com alguns arquivos de texto (exemplo), nós precisamos fecha-los manualmente (no finally) e pode acontecer de esquecermos de fecha-lo, podemos usar o try with resources, basta abrir um parênteses no try, e definir o objeto lá, no final, ele fechará automaticamente aquele arquivo.

## CRIAR EXCEPTIONS CUSTOMIZADAS

Para criar exceptions customizadas, você cria uma nova classe (geralmente terminada em Exception) que herde de exception (ou suas subclasses) e pronto.

