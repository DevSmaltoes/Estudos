## EXCEPTIOS

Quando ocorre um erro em java, ele para toda a execução do projeto, o que em sistemas corporativos grandes, ou projetos que utilizam a memória do jvm, pode não ser muito legal, para isso, existe as excessões.

## TRY CATCH FINALLY

1) TRY: faz aquele comando
2) catch (tipo de erro): caso ocorra um erro compativel ao passado, ele executa aquele comando
3) FINALLY: sempre executa no final. (opcional)

## VERIFICADAS --- CHECKED

São excessões que você precisa tratar, por varios fatores externos (falta de permissão, etc), como o IOException. Ele é um `throws`.

## INVERIFICADAS --- UNCHECKED

São exceções que o compilador não obriga você a tratar ou declarar. São subclasses de RuntimeException; frequentemente indicam argumentos inválidos ou erros de lógica

## THROW

Ele cria e lança uma exception, útil para tratamento de erros.

## THROWS

Ele não trata aquele problema, ele faz com que quem esteja o chamando, trate o erro

