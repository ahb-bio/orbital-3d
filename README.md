# Orbital 3D

Laboratório de biologia para explorar moléculas, células e replicação do DNA com gestos, mouse ou toque.

**[Abrir no navegador](https://ahb-bio.github.io/orbital-3d/)** · **[Downloads para Windows e Android](https://github.com/ahb-bio/orbital-3d/releases/latest)**

**[Manual de uso](MANUAL.md)** · [Configurar as mãos](MANUAL.md#configurar-as-mãos) · [Atualizar no Android](MANUAL.md#atualizar-no-android)

Na versão 3.9, toque em **Ajuda** para consultar o manual dentro do aplicativo. No Android, o botão fica na barra inferior em modo retrato e o manual funciona offline. Busque por **pinça**, por exemplo, e toque em **Fechar** para retomar os gestos.

## Primeiros passos

- **Windows** — abra o site no Edge ou Chrome. Também é possível baixar o HTML da Release e abri-lo no navegador. A versão web carrega bibliotecas e modelos pela internet.
- **Android** — use o APK da Release em Android 8 ou posterior com WebView atualizado. A câmera é opcional. Os modelos e o rastreamento estão incluídos no aplicativo.
- **Controles** — ative a câmera e una indicador e polegar para mover. Use duas pinças para ampliar. Em Separar, puxe uma organela ou uma fita do DNA. Em Inspecionar, faça uma pinça sobre a estrutura.
- **Replicação** — abra o DNA, separe as fitas e escolha Replicar DNA. Arraste um nucleotídeo até a base correspondente. Em Enzimas, conduza as etapas da forquilha de replicação bacteriana.

As representações são didáticas. O tamanho das organelas, as formas das enzimas e os comprimentos dos fragmentos foram simplificados. As referências estão em Sobre os modelos na versão web.

## Privacidade

A detecção de mãos usa o dispositivo local. O reconhecimento de voz opcional da versão web pode enviar áudio ao serviço do navegador. O Android usa a câmera para gestos e internet para verificar atualizações no GitHub. Desde a versão 3.8, o download depende da sua escolha e a instalação exige confirmação do Android. A versão 3.7 precisa ser atualizada manualmente uma vez. A versão Android não inclui todos os controles de gravação e voz da versão web.

## Código e distribuição

- docs/index.html é a versão Windows e a origem do GitHub Pages no branch main.
- android contém a interface móvel, a Activity, o manifesto e a preparação de recursos.
- Para gerar um APK local, entre em android e execute build.ps1 com PowerShell 7.4+, JDK 17, Node 20+, Android SDK 35 e Build Tools 35.0.0. Configure JAVA_HOME, ANDROID_HOME, ORBITAL_KEYSTORE, ORBITAL_ALIAS e ORBITAL_PASSWORD. Use uma chave própria para builds independentes. Apenas a chave original permite atualizar as instalações oficiais.
- Para publicar uma nova versão, atualize as interfaces e os números do manifesto, teste, envie o código ao main e execute o script release.ps1 com a versão e o caminho do APK assinado. O script exige GitHub CLI autenticada e apksigner e aapt2 no PATH. Ele verifica a assinatura e publica os arquivos Android, Windows e SHA256SUMS.txt no mesmo lançamento. As atualizações do Pages acompanham a pasta docs.

## Componentes

[Three.js](https://github.com/mrdoob/three.js) r169 (MIT), [MediaPipe Tasks Vision](https://github.com/google-ai-edge/mediapipe) 0.10.14 (Apache 2.0), modelos Hand Landmarker e Selfie Segmenter do Google. As licenças de terceiros permanecem com seus respectivos titulares.
