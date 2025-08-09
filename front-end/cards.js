const API_BASE = 'http://localhost:8080';

async function fetchCards() {
  const res = await fetch(`${API_BASE}/cards/cardsAll`);
  if (!res.ok) return [];
  return await res.json();
}

function renderCards(cards) {
  const container = document.getElementById('cardsContainer');
  container.innerHTML = '';
  cards.forEach((card) => {
    const cardDiv = document.createElement('div');
    cardDiv.className = 'card';
    cardDiv.innerHTML = `
      <div class="card-inner">
        <div class="card-front">${card.front}</div>
        <div class="card-back">${card.back}</div>
      </div>
      <div class="card-actions">
        <button class="btn-delete">Deletar</button>
        <button class="btn-edit">Editar</button>
      </div>
    `;
    // Flip ao clicar na área do card (não nos botões)
    cardDiv.querySelector('.card-inner').addEventListener('click', (e) => {
      if (e.target.tagName.toLowerCase() === 'button') return;
      cardDiv.classList.toggle('flipped');
    });
    // Deletar
    cardDiv.querySelector('.btn-delete').addEventListener('click', async (e) => {
      e.stopPropagation();
      if (confirm('Tem certeza que deseja deletar este card?')) {
        await fetch(`${API_BASE}/cards/deleteCard/${card.id}`, { method: 'DELETE' });
        loadCards();
      }
    });
    // Editar
    cardDiv.querySelector('.btn-edit').addEventListener('click', (e) => {
      e.stopPropagation();
      openEditModal(card);
    });
    container.appendChild(cardDiv);
  });
}

// Modal de edição
function openEditModal(card) {
  let modal = document.getElementById('editModal');
  if (!modal) {
    modal = document.createElement('div');
    modal.id = 'editModal';
    modal.style.position = 'fixed';
    modal.style.top = '0';
    modal.style.left = '0';
    modal.style.width = '100vw';
    modal.style.height = '100vh';
    modal.style.background = 'rgba(0,0,0,0.5)';
    modal.style.display = 'flex';
    modal.style.alignItems = 'center';
    modal.style.justifyContent = 'center';
    modal.innerHTML = `
      <div style="background:#fff; padding:2rem; border-radius:8px; min-width:300px;">
        <h3>Editar Card</h3>
        <form id="editCardForm">
          <input type="text" id="editFront" placeholder="Frente" required style="width:100%;margin-bottom:1rem;" />
          <textarea id="editBack" placeholder="Verso" required style="width:100%;margin-bottom:1rem;"></textarea>
          <div style="display:flex; gap:1rem; justify-content:flex-end;">
            <button type="button" id="cancelEdit">Cancelar</button>
            <button type="submit">Salvar</button>
          </div>
        </form>
      </div>
    `;
    document.body.appendChild(modal);
  } else {
    modal.style.display = 'flex';
  }
  document.getElementById('editFront').value = card.front;
  document.getElementById('editBack').value = card.back;

  document.getElementById('cancelEdit').onclick = function() {
    modal.style.display = 'none';
  };

  document.getElementById('editCardForm').onsubmit = async function(e) {
    e.preventDefault();
    const newFront = document.getElementById('editFront').value;
    const newBack = document.getElementById('editBack').value;
    await fetch(`${API_BASE}/cards/putCard`, {
      method: 'PUT',
      headers: { 'Content-Type': 'application/json' },
      body: JSON.stringify({ id: card.id, front: newFront, back: newBack, id_usuario: 1 })
    });
    modal.style.display = 'none';
    loadCards();
  };
}
let cards = [];
async function loadCards() {
  cards = await fetchCards();
  renderCards(cards);
}
loadCards();

document.getElementById('cardForm').addEventListener('submit', async function(e) {
  e.preventDefault();
  const front = document.getElementById('front').value;
  const back = document.getElementById('back').value;
  const newCard = {id_usuario: 1, front, back}; // ID do usuário fixo para simplificação
  try {
    const res = await fetch(`${API_BASE}/cards/postCard`, {
      method: 'POST',
      headers: { 'Content-Type': 'application/json' },
      body: JSON.stringify(newCard)
    });
    if (!res.ok) {
      const msg = await res.text();
      alert('Erro ao criar card: ' + msg);
      return;
    }
    loadCards();
    this.reset();
  } catch (err) {
    alert('Erro de rede ao criar card: ' + err);
  }
});
