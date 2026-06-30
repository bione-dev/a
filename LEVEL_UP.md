# Roteiro relâmpago — subir o nível do LinkedIn Connected Apps

> O plugin do IntelliJ mede o **uso real** dos recursos da IDE e atualiza o badge
> sozinho. Não dá pra forjar: o que dá é *passar uma vez* por cada recurso.
> Este projeto já tem bugs/TODOs prontos pra isso. Atalhos abaixo no **keymap VSCode**.

Conecte a conta antes: ícone do LinkedIn na barra de status → **Connect to LinkedIn** → OAuth.

---

## Nível 1 — Escrever + autocompletar
- [ ] Abra `src/practice/OrderProcessor.java`.
- [ ] Em `main`, digite uma nova linha `System.out.` e use **autocompletar** (`Ctrl+Space`).
- [ ] Rode o programa: `Ctrl+F5` (Run) ou clique no ▶ da gutter.
- [ ] Repare na verificação de erros embutida (sublinhados/warnings).

## Nível 2 — Navegação + busca no projeto
- [ ] Caret em `new Order(...)` → **Go to Declaration** (`F12`) → pula pra `Order.java`.
- [ ] **Find in Files** (`Ctrl+Shift+F`) → busque `getQuantity` → veja todas as referências.
- [ ] **Go to File** (`Ctrl+P`) → abra `Order.java` pelo nome.
- [ ] **Find Usages** no método `calc` (botão direito → Find Usages).

## Nível 3 — Refatoração + Git
**Refatoração** (TODOs marcados `[nivel-3]` no código):
- [ ] Caret em `calc` → **Rename** (`F2`) → `calculateDiscountedTotal`.
- [ ] Caret na variável `t` → **Rename** (`F2`) → `total`.
- [ ] Selecione `o.getPrice() * o.getQuantity()` → **Extract Variable** (`Ctrl+Alt+V`).
- [ ] Selecione o corpo do laço → **Extract Method** (`Ctrl+Alt+M`).

**Git/VCS** (a partir daqui o repo já é git — veja "Inicializar Git" no fim):
- [ ] **Commit** (`Ctrl+K`) das mudanças.
- [ ] Crie uma branch: menu Git (canto inferior) → New Branch → `practice/level-up`.
- [ ] Veja o histórico: aba **Git** / Log.

## Nível 4 — Debugger + refatoração avançada
**Corrija o BUG usando o debugger** (marcado `[nivel-4]`):
- [ ] Breakpoint na linha `double total = p.calc(orders);` → toggle com `Ctrl+F8`.
- [ ] **Debug** (`F5`).
- [ ] **Step Into** (`F11`) até o laço; inspecione `sub` e `discount` nas "Variables".
- [ ] Corrija a fórmula: `t = t + sub + discount;`  →  `total += sub - discount;`
- [ ] Use **Evaluate Expression** (Alt+F8) pra testar `sub - discount` ao vivo.
- [ ] Rode de novo e confirme o total correto.

## Nível 5 — Tudo por teclado + IA
- [ ] Refaça uma navegação/refatoração **sem tocar no mouse** (só atalhos acima).
- [ ] Use **Search Everywhere** (`Shift Shift`) pra disparar ações por nome.
- [ ] Abra o **AI Assistant / Junie** e peça uma explicação ou um teste pro `OrderProcessor`.
- [ ] Aceite uma sugestão de IA no editor.

---

## Inicializar Git (se a aba Git não aparecer)
No terminal da IDE (ou no terminal do sistema, na raiz do projeto):

```bash
git init
git add .
git commit -m "Projeto de prática para nível LinkedIn"
```

## Checklist final
Depois de passar uma vez por cada bloco acima, abra o widget do LinkedIn na barra
de status — o nível deve ter subido. Se não atualizar na hora, use mais um ou dois
recursos do bloco e aguarde o plugin sincronizar.
