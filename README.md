# EconomyAdder

[![Release](https://img.shields.io/github/v/release/INISIANTENOOB/EconomyAdder?style=flat-square)](https://github.com/INISIANTENOOB/EconomyAdder/releases/latest)
[![Downloads](https://img.shields.io/github/downloads/INISIANTENOOB/EconomyAdder/total?style=flat-square)](https://github.com/INISIANTENOOB/EconomyAdder/releases)
[![Build](https://img.shields.io/github/actions/workflow/status/INISIANTENOOB/EconomyAdder/build.yml?style=flat-square&label=build)](https://github.com/INISIANTENOOB/EconomyAdder/actions/workflows/build.yml)
[![License](https://img.shields.io/github/license/INISIANTENOOB/EconomyAdder?style=flat-square)](LICENSE)

Plugin de economia para servidores Paper, da 1.21 até a 26.x.

Ele entra no lugar do seu plugin de economia atual e se registra no Vault, então lojas, leilões, minas e qualquer outro plugin que use Vault continuam funcionando normalmente, só que agora com o dinheiro passando pelo EconomyAdder. Além do básico (saldo, pagar, top), ele tem banco com menu, histórico de transações, cheques, bolsa de valores, ranking com NPC/holograma e integração com o Discord.

**[Baixar a última versão](https://github.com/INISIANTENOOB/EconomyAdder/releases/latest)**

## O que tem no plugin

- **Banco com menu**: o `/coins` abre o "Banco Central", com perfil, histórico, ranking, bolsa e envio de dinheiro.
- **Pagamentos**: dá pra mandar dinheiro pra jogador online ou offline. Tem valor mínimo configurável (pra ninguém ficar floodando `/pay 1`) e o jogador pode desligar o recebimento.
- **Histórico**: cada transação fica salva com data, valor e quem enviou/recebeu, num menu com páginas.
- **Cheques**: o jogador transforma saldo num papel e pode trocar, vender ou guardar.
- **Bolsa de valores**: uma porcentagem que sobe e desce de tempos em tempos e mexe no quanto o jogador ganha e gasta.
- **Ranking e Magnata**: top no chat ou em menu. O top 1 vira Magnata, e o plugin pode rodar comandos quando ele muda (dar/tirar grupo no LuckPerms, por exemplo).
- **Ranking visual**: o top aparece em NPCs, ArmorStands ou hologramas no spawn.
- **Discord**: comandos de saldo, top e pagamento pelo Discord (via DiscordSRV) e cargos automáticos pro Magnata e pros ricos.
- **Conversores**: importa os dados de outros 9 plugins de economia, então você não perde o saldo de ninguém na troca.
- **SQLite ou MySQL**, com backups e comando pra migrar de um pro outro.
- Valores no formato `1.000.000,00` ou abreviado (`1M`, `2.5B`...). Cores HEX (`&#RRGGBB`) funcionam em todas as mensagens.

## Requisitos

- Paper (ou fork) **1.21.x até 26.x**
- **Java 21** na 1.21 ou **Java 25** na 26.x (é o mesmo jar)
- [**Vault**](https://www.spigotmc.org/resources/vault.34315/)

Se alguém colocar o plugin numa versão antiga (1.8, 1.16, 1.20...), ele não carrega e só avisa no console, sem stacktrace gigante:

```
[EconomyAdder] Versão não suportada.
[EconomyAdder] Servidor: 1.20.4 (Java 17) | Suportado: 1.21.x até 26.x (Java 21 ou mais novo)
```

Os plugins abaixo são opcionais. Se não estiverem no servidor, a parte que depende deles só fica desligada.

| Plugin | Pra que serve |
|---|---|
| PlaceholderAPI | Placeholders `%economyadder_...%` |
| DiscordSRV | Comandos no Discord, vincular conta e cargos automáticos |
| HolographicDisplays, DecentHolograms ou CMI | Ranking em holograma |
| ProtocolLib / SkinsRestorer | Ranking em NPC com a skin do jogador |
| nChat, Legendchat ou UltimateChat | Tag de Magnata no chat |
| LuckPerms (ou outro compatível com Vault) | Prefixo e sufixo dos jogadores no ranking |

## Instalação

1. Baixe o `EconomyAdder-1.0.0.jar` nas [Releases](https://github.com/INISIANTENOOB/EconomyAdder/releases/latest).
2. Jogue na pasta `plugins/` junto com o Vault.
3. Liga o servidor uma vez pra ele gerar a pasta `plugins/EconomyAdder/`.
4. Configura o `configuration.yml` (banco, saldo inicial, etc.) e reinicia.

> **Atenção com o `save-method`.** Escolha entre `NICK` (servidor pirata) e `UUID` (original) antes de abrir o servidor. Trocar depois obriga a apagar os dados.

## Comandos

### Jogadores

`/coins` (ou `/money`, `/coin`, `/dinheiro`, `/moedas`)

| Comando | O que faz |
|---|---|
| `/coins` | Abre o banco |
| `/coins ver [jogador]` | Mostra o seu saldo ou o de outro jogador |
| `/coins enviar <jogador> <quantia>` | Envia dinheiro (também `pay`) |
| `/coins toggle` | Liga/desliga o recebimento de moedas |
| `/coins top` | Ranking dos mais ricos |
| `/coins vincular` / `desvincular` | Vincula ou desvincula a conta do Discord |
| `/coins ajuda` | Lista os comandos |
| `/cheque criar <valor> [jogador]` | Cria um cheque (se passar um jogador, o cheque vai direto pra ele) |
| `/bolsa` | Mostra a cotação atual da bolsa |

As quantias aceitam abreviação: `250k`, `1.5M`, `3B`.

### Staff

| Comando | O que faz |
|---|---|
| `/coins set <jogador> <quantia>` | Define o saldo |
| `/coins give <jogador> <quantia>` | Adiciona saldo |
| `/coins remover <jogador> <quantia>` | Remove saldo |
| `/coins reset <jogador>` | Zera o saldo |
| `/coins npc add <posição>` | Coloca uma posição do ranking visual onde você está |
| `/coins npc remover <posição>` | Remove uma posição do ranking visual |
| `/bolsa give <jogador> <quantia>` | Dá dinheiro já aplicando a bolsa |
| `/setbolsa <valor>` | Força um valor na bolsa (ex.: `/setbolsa 150`) |

### Administração

`/economyadder` (ou `/ea`, `/eadder`, `/economy`)

| Comando | O que faz |
|---|---|
| `/ea converter <plugin>` | Importa dados de outro plugin de economia |
| `/ea swipedata <tomysql\|tosqlite>` | Migra os dados entre SQLite e MySQL |
| `/ea backup [nome]` | Cria um backup |
| `/ea read <nome> <backup\|restaurar>` | Restaura um backup |
| `/ea forceupdate` | Atualiza o ranking na hora |
| `/ea rankingdebug` | Limpa entidades do ranking visual que ficaram pra trás (útil depois de crash) |

> Restaurar um backup **apaga todos os dados atuais** e coloca os do backup no lugar.

## Permissões

`/coins`, `/coins ver`, `/coins top`, `/coins ajuda` e `/bolsa` são liberados pra todo mundo.

| Permissão | Libera |
|---|---|
| `economyadder.command.pay` | Enviar dinheiro |
| `economyadder.togglecoins` | `/coins toggle` |
| `economyadder.command.check` | Criar cheques |
| `economyadder.bypass` | Enviar dinheiro mesmo pra quem desligou o recebimento |
| `economyadder.command.help.staff` | Ver os comandos de staff no `/coins ajuda` |
| `economyadder.command.set` | `/coins set` |
| `economyadder.command.add` | `/coins give` |
| `economyadder.command.remove` | `/coins remover` |
| `economyadder.command.reset` | `/coins reset` |
| `economyadder.command.ranking.help` | `/coins npc` |
| `economyadder.command.npc.add` | `/coins npc add` |
| `economyadder.command.npc.remove` | `/coins npc remover` |
| `economyadder.purse.give` | `/bolsa give` |
| `economyadder.setpurse` | `/setbolsa` |
| `economyadder.admin` | Tudo do `/economyadder` |

## Placeholders

Precisa do PlaceholderAPI.

| Placeholder | Retorna |
|---|---|
| `%economyadder_amount%` | Saldo do jogador, formatado |
| `%economyadder_tycoon%` | Tag do jogador (Magnata / Rico), se tiver |
| `%economyadder_tycoon_name%` | Nome do Magnata atual |
| `%economyadder_purse%` | Valor da bolsa, formatado |
| `%economyadder_purse_only_value%` | Só o número da bolsa |
| `%economyadder_purse_icon%` | Valor da bolsa com seta de tendência (➚ ➘ ➫) |

Nos plugins de chat suportados, é só usar `{tycoon}` no formato da mensagem.

## Configuração

Tudo fica em `plugins/EconomyAdder/`:

- `configuration.yml`: banco de dados, save-method, saldo inicial, valor mínimo, bolsa, cheques e backup automático
- `messages.yml`: mensagens, nome da moeda e as letras da abreviação (`k`, `M`, `B`...)
- `inventories.yml`: layout e itens dos menus
- `ranking.yml`: intervalo de atualização, tamanho do top, tags, comandos do Magnata, cargos do Discord e ranking visual
- `discord.yml`: prefixo, emojis e embeds do bot
- `conversors.yml`: conexões dos plugins que você quer importar
- `npcs.yml`: posições do ranking visual (o próprio plugin mexe nesse)

O básico do `configuration.yml`:

```yaml
database:
  type: 'sqlite'            # sqlite ou mysql

plugin:
  configuration:
    autobackup: false       # faz backup quando o servidor desliga
    save-method: NICK       # NICK (pirata) ou UUID (original)
    initial-balance: 1500   # saldo de quem entra pela primeira vez
    min-value: 1000000      # mínimo pra /coins enviar
    purse:
      enable: true
      minValue: 75
      maxValue: 125
      nextUpdate: 600       # em segundos
    check:
      enable: true
      min-value: 1000000
```

E no `messages.yml` você escolhe o formato dos números:

```yaml
format-type: 'LETTER'   # LETTER = 1k, 1M, 1B | DECIMAL = 1.000.000,00
```

## Bolsa de valores

A cada `nextUpdate` segundos a bolsa sorteia um valor entre `minValue` e `maxValue`. O 100 é o ponto neutro:

- **acima de 100%**, a bolsa tá em alta: o jogador ganha mais vendendo e paga mais comprando;
- **abaixo de 100%**, é o contrário.

Ela é aplicada em tudo que passa pelo Vault e no `/bolsa give`. Pra que a recompensa de outro plugin (uma mina, por exemplo) seja afetada, troque o `/money give` dele por `/bolsa give`.

Quando a bolsa muda, todo mundo recebe um aviso com a cotação antiga e a nova. A mensagem de "você ganhou/deixou de ganhar X" pode aparecer na action bar, no chat ou ser desligada, e dá pra silenciar em mundos específicos (`messageDisabledWorlds`), o que é útil na mina pra não floodar.

## Cheques

- `/cheque criar <valor>` tira o valor do saldo e te dá um papel com o valor gravado nele.
- Clique direito com o cheque na mão pra resgatar.
- Agachado + clique direito resgata todos os cheques do inventário de uma vez.

## Ranking e Magnata

O top é atualizado a cada `update-delay` segundos (dá pra forçar com `/ea forceupdate`) e pode ser mostrado no chat ou num menu. O primeiro lugar ganha a tag de Magnata e os outros do top ficam com a tag de Rico.

Quando o Magnata muda, o plugin anuncia no servidor e roda os comandos que você configurar:

```yaml
commands:
  - 'lp user $currentTycoon parent add Tycoon'
  - 'lp user $lastTycoon parent remove Tycoon'
```

Pro ranking visual, escolha o tipo em `ranking.yml` → `visual.type`:

- `ARMORSTAND`: ArmorStand com a cabeça do jogador e armadura de couro colorida
- `NPC`: NPC com a skin do jogador
- `HOLOGRAM`: um holograma com o top inteiro (HolographicDisplays, DecentHolograms ou CMI)
- `NOTHING`: desliga (o servidor inicia um pouco mais rápido)

Depois é só ir no lugar e usar `/coins npc add <posição>`.

## Discord

Precisa do DiscordSRV, que é quem cuida de vincular a conta (`/coins vincular`). Ative em `discord.yml`. O prefixo padrão é `coins!`:

| Comando | O que faz |
|---|---|
| `coins!money [jogador]` | Saldo, quanto movimentou e a última transação |
| `coins!top` | Ranking |
| `coins!pay <jogador> <quantia>` | Inicia uma transferência |
| `coins!confirmar` | Confirma a transferência |
| `coins!help` | Lista os comandos |

Os embeds são todos configuráveis (cor, imagem, campos, emojis). Em `ranking.yml` → `discordRoleId` você coloca os cargos que o Magnata e os ricos recebem automaticamente.

## Vindo de outro plugin de economia

Dá pra importar de: AtlasEconomy, StormEconomy, JH_Economy, yEconomy, TuskEconomy, SOEconomy, SolaryEconomy, Essentials e iConomy.

1. No `conversors.yml`, coloque `use: true` no plugin de origem e configure a conexão (MySQL ou o arquivo SQLite).
2. Reinicie o servidor.
3. Rode `/ea converter <plugin>`.

Antes de converter, o plugin salva um ponto de restauração em `plugins/EconomyAdder/restauration`. Se der algum problema no meio, é só usar `/ea read <nome> restaurar`.

## Backups e troca de banco

- Backup manual: `/ea backup [nome]`
- Backup automático: `autobackup: true`, que salva toda vez que o servidor desliga
- Backups com mais de 7 dias em `plugins/EconomyAdder/backups` são apagados sozinhos
- Pra passar de SQLite pra MySQL (ou o contrário): configure o banco novo, reinicie e rode `/ea swipedata tomysql` (ou `tosqlite`)

## Para desenvolvedores

Se for só mexer em saldo, use a API do Vault mesmo, que ela já passa pelo histórico, pela bolsa e pelos eventos do EconomyAdder. Pra coisas mais específicas, coloque o jar como `compileOnly` e `depend`/`softdepend: [EconomyAdder]` no seu `plugin.yml`.

```java
EconomyAdderAPI api = EconomyAdderAPI.getInstance();

// jogador online: nunca é null (cria a conta se precisar)
Account account = api.findAccountByPlayer(player);
double saldo = account.getBalance();

// jogador offline: pode ser null
Account offline = api.findAccountByPlayer(offlinePlayer);

// mais rico (true = quem mais movimentou, em vez de quem tem mais saldo)
SimpleAccount top = api.getTopPlayer(false);

// bolsa (null se estiver desativada)
PurseAPI purse = PurseAPI.getInstance();
if (purse != null) {
    int valor = purse.getPurse();
    purse.setPurse(110);
}
```

Eventos disponíveis:

| Evento | Cancelável | Quando |
|---|:---:|---|
| `MoneyGiveEvent` | sim | Saldo adicionado por comando |
| `MoneySetEvent` | sim | Saldo definido por comando |
| `MoneyWithdrawEvent` | sim | Saldo removido por comando |
| `MoneyChangeEvent` | não | Saldo de alguém mudou |
| `TransactionRequestEvent` | sim | Um jogador tenta pagar outro |
| `AsyncPurseUpdateEvent` | sim | A bolsa vai atualizar |
| `AsyncRankingUpdateEvent` | sim | O ranking vai atualizar |
| `AsyncMoneyTopPlayerChangedEvent` | sim | O Magnata mudou |

Os eventos `Async*` rodam fora da thread principal, então cuidado ao mexer no mundo dentro deles.

## Compilando

Precisa do JDK 21 ou mais novo:

```bash
./gradlew build
```

O jar sai em `build/libs/`. As APIs de CMI, DiscordSRV e UltimateChat vêm do Maven como `compileOnly`, então não precisa baixar nada à mão.

O plugin é compilado contra a API da 1.21 e roda até a 26.x porque não usa NMS. As classes `EconomyAdder` e `ServerCompatibility` são compiladas pra Java 8 de propósito, pra conseguirem mostrar o aviso de "versão não suportada" em servidor antigo. Então nada de `val` ou API nova do Java nelas.

Pra testar se compila em outra versão do Paper (na 26.x precisa do JDK 25):

```bash
./gradlew compileJava -PpaperApi=26.3.build.263-stable
```

## Licença

[MIT](LICENSE). Pode usar, modificar e redistribuir à vontade, só mantenha o aviso de licença.

---

Feito por [INISIANTENOOB](https://github.com/INISIANTENOOB).
