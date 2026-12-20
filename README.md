Estruturas de Dados em Java
Repositório de exercícios desenvolvidos durante o semestre para praticar estruturas de dados e algoritmos usando Java.

Os exercícios incluem fila circular, árvore binária de busca, árvore AVL, árvore para decodificação de código Morse e tabela hash com encadeamento. O objetivo é registrar meu aprendizado e apresentar exemplos de código que posso explicar e continuar aprimorando.

Este projeto foi desenvolvido em contexto acadêmico. As implementações estão em revisão; consulte a seção Pontos a revisar para conhecer melhorias identificadas.

Acessar o repositório
Acesse o projeto pelo link:

Abrir meu repositório no GitHub

Troque SEU-USUARIO pelo seu nome de usuário do GitHub. Se o repositório for público, qualquer pessoa com o link poderá visualizá-lo. Se for privado, será necessário conceder acesso às pessoas que quiserem consultá-lo.

O que você encontrará
Fila circular: inserção, remoção, consulta de elementos, impressão e combinação de filas ordenadas.
Árvore binária de busca: inserção, busca e remoção.
Árvore AVL: inserção, remoção, balanceamento e percursos.
Árvore Morse: uso de uma árvore binária para decodificar letras e números em código Morse.
Tabela hash: cálculo de índice, tratamento de colisões com listas encadeadas e busca.
Os arquivos compartilhados até agora não identificam um exercício de pilha. Se você tiver esse exercício, poderá adicioná-lo ao repositório depois de separar e revisar o código.

Como navegar pelo projeto
Depois de abrir a página do repositório no GitHub:

Consulte este README.md para entender o conteúdo e as instruções.
Abra a pasta da estrutura que deseja conhecer, como fila, arvore ou hash.
Abra os arquivos .java para ler a implementação.
Procure a classe principal do exercício, normalmente identificada por um nome como MainFila ou MainArvoreAVL, para ver os exemplos de execução.
Confira os comentários e os casos de teste, quando estiverem disponíveis.
Como baixar ou clonar o projeto
Baixar pelo site do GitHub
Abra o repositório pelo link acima.
Clique no botão Code.
Escolha Download ZIP.
Extraia o arquivo baixado para uma pasta do seu computador.
Abra essa pasta em uma IDE com suporte a Java.
Clonar com o GitHub Desktop
Abra a página do repositório no GitHub.
Clique em Code e escolha a opção para abrir ou clonar com o GitHub Desktop.
Escolha onde salvar a cópia local.
Abra a pasta clonada na sua IDE.
Organização do projeto
A estrutura recomendada para os arquivos Java é:

src/main/java/br/com/seunome/estruturas/fila/
FilaCircular.java
MainFila.java
src/main/java/br/com/seunome/estruturas/arvore/busca/
ArvoreBinaria.java
MainArvoreBinaria.java
src/main/java/br/com/seunome/estruturas/arvore/avl/
ArvoreAVL.java
NoAVL.java
MainArvoreAVL.java
src/main/java/br/com/seunome/estruturas/arvore/morse/
ArvoreMorse.java
MainMorse.java
src/main/java/br/com/seunome/estruturas/hash/
HashEncadeamento.java
MainHash.java
ListaEncadeada.java
Linha.java
src/test/java/ — testes automatizados, quando forem adicionados.
README.md — guia do repositório.
.gitignore — arquivos gerados ou temporários que não devem ser publicados.
Troque seunome pelo nome de pacote escolhido. Os diretórios precisam corresponder à declaração package no início dos arquivos Java. Cada classe public deve ficar em um arquivo com o mesmo nome; por exemplo, ArvoreAVL deve estar em ArvoreAVL.java.

Arquivos originais usados como ponto de partida
Os arquivos que deram origem aos exercícios são:

Fila.txt — fila circular.
ArvoreBinaria.txt — árvore binária de busca.
ArvoreAVL.txt ou ArvoreAVL.java — árvore AVL.
Arvorebinaria2.txt — árvore para decodificação de código Morse.
Hash.txt — hashing com lista encadeada.
ReHash.txt — conteúdo a conferir antes de decidir onde se encaixa.
ExerciciosJava.java — aparece com tamanho zero na lista de arquivos; verifique antes de usar.
Os arquivos .txt servem como referência para recuperar os exercícios. No projeto organizado, coloque o código em arquivos .java separados e evite manter cópias duplicadas das mesmas classes.

Como executar um exercício
Instale ou configure o Java e uma IDE, como IntelliJ IDEA, Eclipse ou VS Code com as extensões de Java.
Baixe ou clone o repositório e abra a pasta do projeto na IDE.
Confira se cada classe está no arquivo correto e se os pacotes correspondem às pastas.
Localize a classe principal do exercício que deseja executar.
Execute essa classe pela IDE e confira a saída no console.
Consulte as instruções específicas do exercício, caso estejam documentadas na pasta correspondente.
As instruções exatas podem variar conforme a organização final do projeto e a IDE utilizada. Registre aqui a versão do Java e as configurações confirmadas depois de preparar o projeto.

Pontos a revisar
Antes de usar o repositório como demonstração de conhecimento, quero revisar estes pontos:

Percursos da AVL: os métodos de pré-ordem e pós-ordem chamam emOrdem durante a recursão. Corrigir as chamadas para percorrer os nós na ordem correspondente.
Impressão da AVL: conferir se os métodos de impressão chamam o percurso correto.
Fila vazia: Primeiro e Ultimo avisam quando a fila está vazia, mas ainda tentam acessar um elemento. Definir um comportamento seguro para esse caso.
Combinação de filas: Merge remove elementos das filas originais. Documentar esse comportamento ou alterar o método para preservar as filas de entrada.
Tabela hash: deixar claro se a busca retorna o índice da tabela ou o valor encontrado. Conferir também o comportamento para chaves negativas.
Organização do hashing: manter uma única definição de Hash e separar as classes auxiliares, como Linha e ListaEncadeada.
Árvore binária: documentar como valores repetidos são tratados.
Testes: adicionar verificações para casos normais e casos de borda antes de afirmar que há testes automatizados.
Próximas melhorias
Adicionar testes automatizados para cada estrutura.
Incluir uma pilha, caso o exercício correspondente esteja disponível.
Documentar exemplos de entrada e saída.
Explicar a complexidade das principais operações.
Revisar nomes, validações e mensagens de erro.
Registrar a versão do Java usada para desenvolver e executar o projeto.
Sobre o projeto
Este repositório reúne exercícios acadêmicos feitos para praticar estruturas de dados em Java. Ele mostra meu processo de aprendizado e está em evolução, com revisão das implementações, organização dos arquivos e inclusão gradual de testes.
