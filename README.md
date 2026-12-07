# Jarvis Mobile — Starter 0.1.0

Aplicativo Android nativo em Kotlin + Jetpack Compose. Este pacote é o esqueleto inicial:
interface, contratos para IA híbrida, memória, voz e execução controlada de ações.

## Requisitos

- Android Studio recente
- JDK 17
- Android SDK 35
- Gradle sincronizado pelo Android Studio

## Abrir

1. Extraia o ZIP.
2. Abra a pasta `JarvisMobile` no Android Studio.
3. Aguarde a sincronização do Gradle.
4. Execute no aparelho ou emulador.

## Arquitetura

- `ai/`: interface comum para IA na nuvem e modelo local.
- `memory/`: contrato para memória local SQLite/Room.
- `voice/`: contratos para reconhecimento, síntese e palavra de ativação.
- `actions/`: ações do aparelho e barreira de autorização.
- `ui/`: interface inicial.

## Importante

A tela atual é um protótipo visual. Os botões ainda não capturam áudio nem chamam IA.
Nenhuma chave de API deve ser colocada no APK. A integração Gemini será feita por um
backend intermediário com segredo armazenado no servidor.

O modo híbrido será implementado em etapas: recursos leves locais (memória, estado,
detecção de ativação e, se suportado, reconhecimento de voz) e Gemini para tarefas
que precisem de um modelo mais capaz. Um modelo generativo local só será habilitado
após teste real de memória, desempenho, temperatura e bateria no aparelho.

A ativação por palavra-chave em segundo plano exige implementação específica de
serviço em primeiro plano, permissão de microfone, notificação persistente e respeito
às restrições da versão Android instalada. Este starter não inicia escuta em segundo plano.

## Próximas etapas

1. Confirmar compilação no Android Studio.
2. Implementar tela de chat e TTS.
3. Implementar reconhecimento de voz sob ação explícita.
4. Criar backend seguro para Gemini e roteador híbrido.
5. Implementar Room para memória.
6. Integrar detector de palavra-chave e serviço de primeiro plano.
7. Implementar ações Android individualmente, com permissões e confirmações.
