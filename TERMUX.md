# Desenvolver Jarvis Mobile usando apenas Android + Termux

## Papel do Termux

Use o Termux para editar os arquivos, controlar o Git e futuramente executar o backend/API.
A compilação Android será feita pelo GitHub Actions, pois o Android Gradle Plugin depende
de ferramentas do SDK que normalmente são distribuídas para Linux x86_64; compilar
diretamente no Termux ARM64 costuma exigir adaptações frágeis.

## Preparar o Termux

Instale o Termux atualizado (preferencialmente F-Droid ou GitHub oficial) e execute:

```bash
pkg update && pkg upgrade -y
pkg install git nano unzip openssh nodejs-lts python -y
termux-setup-storage
```

Extraia o ZIP do projeto em uma pasta no armazenamento interno, por exemplo:

```bash
mkdir -p ~/projetos
cp /sdcard/Download/JarvisMobile-Starter-0.1.0.zip ~/projetos/
cd ~/projetos
unzip JarvisMobile-Starter-0.1.0.zip
cd JarvisMobile
```

## Enviar para o GitHub

Crie um repositório vazio chamado `JarvisMobile` na sua conta do GitHub. Depois:

```bash
git init
git add .
git commit -m "Initial Jarvis Mobile project"
git branch -M main
git remote add origin https://github.com/SEU_USUARIO/JarvisMobile.git
git push -u origin main
```

Troque `SEU_USUARIO` pelo seu usuário real do GitHub.

## Gerar APK

O workflow `.github/workflows/android.yml` compila o APK automaticamente quando você envia
alterações para a branch `main`. Também pode iniciar manualmente em GitHub > Actions >
Build Jarvis Mobile APK > Run workflow.

Quando terminar, abra a execução e baixe o artefato `jarvis-mobile-debug-apk`.
O APK de depuração estará dentro do ZIP do artefato.

## Segurança

- Nunca coloque chaves Gemini dentro do aplicativo ou do repositório.
- Não envie arquivos `.env`, tokens ou senhas ao GitHub.
- O serviço de microfone em segundo plano ainda não está implementado.
- Conceda permissões Android somente quando cada recurso for adicionado e explicado.
