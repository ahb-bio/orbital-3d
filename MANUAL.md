# Manual do Orbital 3D

[Iniciar no navegador](https://ahb-bio.github.io/orbital-3d/) · [Baixar a versão estável](https://github.com/ahb-bio/orbital-3d/releases/latest) · [Voltar ao projeto](README.md)

Na versão 3.9, toque em **Ajuda** para consultar o manual dentro do aplicativo. No Android, o botão fica na barra inferior em modo retrato e o manual funciona offline. Busque por **pinça**, por exemplo, e toque em **Fechar** para retomar os gestos.

## Comece em um minuto

1. No Windows, abra o site no Edge ou Chrome. No Android 8 ou superior, instale o APK oficial e mantenha o Android System WebView atualizado.
2. Em **Biblioteca**, escolha **Água** para praticar. Escolha **Mover**. No celular, o DNA já aparece ao iniciar.
3. Clique em **Ativar câmera** no computador ou **Câmera** no Android e autorize o acesso. Ilumine a frente das mãos e deixe os pulsos e os dedos inteiros no enquadramento.
4. Com os dedos abertos, aproxime o cursor de um hidrogênio. Una indicador e polegar, mova a mão e abra os dedos para soltar.
5. Pince os dois hidrogênios, um com cada mão. Afaste as mãos lateralmente para ampliar. Gire a linha entre os dedos para rodar a molécula.

Sem câmera, use o mouse ou o toque. Se houver objetos sobrepostos, abra **Opções → Selecionar** e escolha pelo nome e número.

## Gestos e botões

Para abrir menus, mostre **uma mão**. Feche a pinça sobre o ícone e abra os dedos antes de escolher outra opção. Manter a mão parada não seleciona. Se estiver segurando um objeto, solte-o primeiro.

| O que fazer | Como controlar |
|---|---|
| Mover e soltar | Pince com indicador e polegar. Abra os dedos para soltar. |
| Virar como um cubo | Com Pulso 3D ativo, mantenha a pinça e gire a mão. |
| Inclinar em X e Y | Pince com o dedo médio e o polegar. Mova na vertical ou horizontal. O cursor fica roxo. |
| Girar em profundidade | Segure o mesmo objeto com as duas mãos. Aproxime uma da câmera e recue a outra. |
| Retomar o zoom | O giro em profundidade trava a escala. Solte ambas as mãos e pince de novo. |
| Mover dois objetos | Pince um objeto diferente com cada mão. |
| Recuperar um objeto | Selecione-o e use **Centralizar** para restaurar posição, escala e orientação. |
| Remover | Selecione **Excluir** e confirme **Sim, excluir**. Excluir uma peça destacada devolve a peça. |

**Mouse** — arraste com o botão esquerdo, incline com o direito e amplie com a roda. Shift + roda gira no plano. A tecla R alterna Girar 3D.

**Android** — arraste com um dedo. Abra, feche ou gire dois dedos para transformar o objeto. Para inclinar, ative **Opções → Ferramentas → Girar 3D** e arraste. Desative para voltar a mover. Use **•••** para ver mais ícones nas telas menores.

## Configurar as mãos

No navegador, use os controles do cabeçalho e da parte inferior. No Android, abra **Opções → Ferramentas → Peças 3D → Ajustes** para calibrar a pinça e alternar Pulso e Oclusão. Os três controles numéricos ficam disponíveis na interface de computador.

### Calibração da pinça

1. Ligue a câmera e escolha **Calibrar pinça**. Mantenha apenas uma mão visível.
2. Una as pontas do polegar e do indicador na distância em que vai trabalhar. Mantenha a mão estável enquanto a contagem chega a 24 amostras.
3. Abra os dedos e experimente pegar e soltar a molécula. Repita se mudar muito a distância ou se aparecer **Tentar calibrar**.

A calibração usa um limite comum às duas mãos. O programa leva em conta o tamanho aparente da palma. Os valores abaixo são unidades internas, não centímetros. Comece pelos padrões e mude um ajuste por vez.

| Controle | Padrão | Quando ajustar |
|---|---|---|
| Pinça mais fácil | 34 de 20–60 | Aumente se os dedos se tocam e nada é segurado. Reduza se o objeto é pego antes de fechar a pinça. |
| Suavização | 60 de 0–90 | Aumente se o cursor treme. Reduza se a resposta parece atrasada. |
| Profundidade | 100 de 0–200 | Reduza se o zoom vira giro involuntariamente. Em zero, o movimento para frente e para trás deixa de ativar o giro por profundidade. |
| Pulso 3D | Ligado | Desligue para deslocar o objeto sem acompanhar a orientação da mão. |
| Oclusão | Ligada | Mostra partes dos dedos à frente do modelo. Desligue se aparecerem recortes nas bordas. |

O cursor verde indica uma captura ativa. Se aparecer amarelo, solte e feche a pinça em uma parte visível. Em PNGs, áreas transparentes não seguram a imagem. A câmera comum estima profundidade pela variação do tamanho das mãos. Evite cruzar os pulsos ou esconder os dedos.

## Explorar a biblioteca

**Inspecionar** — pince uma região para abrir sua ficha. Experimente o ferro da hemoglobina ou as cristas da mitocôndria. Volte a **Mover** para manipular o objeto.

**Separar** — em uma célula animal, pince uma mitocôndria e puxe. Amplie a peça com duas mãos. Devolva o centro da peça ao círculo e solte quando ele ficar verde. **Reencaixar** faz a devolução automática. Na célula vegetal, experimente um cloroplasto.

**Importar** — carregue PNG com transparência ou um modelo GLB, glTF, OBJ ou STL. Prefira GLB sem compressão com recursos incorporados. As fichas científicas e as peças separáveis são preparadas para os modelos da biblioteca. Um arquivo externo não recebe essas informações automaticamente.

## Replicação do DNA

### Montar as duas moléculas filhas

1. Adicione **DNA**. Ative **Separar** e puxe uma fita com cada mão. Solte as duas quando estiverem afastadas.
2. Pince **Replicar DNA**. Cada círculo mostra a base do molde, não a que deve ser levada.
3. Arraste o nucleotídeo complementar e solte no círculo. Para A use dTTP, para T use dATP, para C use dGTP e para G use dCTP.
4. Acompanhe a síntese em 5′ → 3′. Gire a hélice arrastando-a. Use **Desfazer**, **Automático** e **Pausar** conforme necessário.
5. Após os 44 encaixes nos dois moldes, escolha **Concluir**. Cada filha conserva uma fita parental e contém uma fita nova dourada.

### Enzimas e fragmentos de Okazaki

Abra **Enzimas** ou o ícone 🧬. Pince o cartão indicado, leve-o ao círculo na forquilha e solte. É possível usar também toque ou mouse. Se errar, escolha novamente. A atividade tem 21 etapas.

| Etapa | O que observar |
|---|---|
| Helicase | A dupla hélice se abre na forquilha. |
| Primase | O iniciador de RNA aparece em rosa. |
| DNA polimerase III | A fita contínua acompanha a forquilha. A outra cresce em três fragmentos numerados na direção oposta. |
| DNA polimerase I | Os iniciadores são substituídos por DNA. |
| Ligase | As junções restantes são seladas. |

A atividade representa um trecho simplificado de replicação bacteriana. As etapas foram separadas para estudo. Os tamanhos dos fragmentos, as formas das enzimas e a escala das organelas são ilustrativos. Consulte [OpenStax, replicação em procariontes](https://openstax.org/books/biology-2e/pages/14-4-dna-replication-in-prokaryotes).

## Apresentar uma aula

- **Desenhar** usa a pinça como caneta. **Laser** acompanha o indicador. Use **Desfazer traço** para remover o último traço.
- **Apresentação** oculta as barras. Saia com Esc, o botão Sair ou Voltar no Android.
- **Fundo virtual** usa recorte automático da pessoa. Desative para aliviar o processamento.
- **No computador**, salve e abra cenas .orbital. Abrir uma cena substitui a atual. Salve antes de trocar. Para gravar, marque Áudio somente se desejar microfone, clique em Gravar e depois em Parar e salvar.
- **Voz no navegador** depende de compatibilidade e pode enviar áudio ao serviço de reconhecimento. Depois de ativar, experimente “Orbital, adicionar DNA”, “Orbital, centralizar”, “Orbital, laser”, “Orbital, mover” e “Orbital, parar voz”.

## Atualizar no Android

Quem usa a versão 3.7 ou anterior precisa instalar manualmente o [APK oficial](https://github.com/ahb-bio/orbital-3d/releases/latest) da versão 3.8 ou superior uma vez, sem desinstalar a versão anterior.

A partir da versão 3.8, o app consulta a última Release estável ao abrir ou retomar o aplicativo, respeitando um intervalo de seis horas após uma consulta bem-sucedida. **↻ Atualizações** verifica na hora. O laboratório funciona offline. A consulta e o download precisam de internet.

Se houver uma versão mais recente, escolha **Baixar** ou **Mais tarde**. O aplicativo verifica o arquivo, o pacote, o número da versão e o certificado. O Android pode pedir que você permita a instalação por esta fonte. Autorize somente se reconhecer o Orbital. Confirme no instalador do sistema. A permissão pode ser revogada depois. A atualização reinicia o aplicativo.

## Se algo não funcionar

| Sintoma | O que verificar |
|---|---|
| Câmera não abre | Permissão de câmera no site ou no app, outro programa usando a câmera e WebView ou navegador atualizado. |
| Modelo 3D não aparece | WebGL e aceleração gráfica. No navegador, confira também a internet. |
| Objeto gira ao arrastar | Desligue Girar 3D e Pulso 3D e escolha Mover. |
| Menu não responde | Solte o objeto, deixe uma mão à vista, abra os dedos e pince novamente sobre o botão. |
| Atualização indisponível | Teste a conexão, tente mais tarde ou consulte as Releases oficiais. Não instale arquivos de fontes desconhecidas. |
