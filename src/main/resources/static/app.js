const API_BASE = '/api';

// Inicialização
document.addEventListener('DOMContentLoaded', () => {
    loadTarefas();
    loadOptions();

    document.getElementById('taskForm').addEventListener('submit', function (e) {
        e.preventDefault();
        saveTarefa();
    });
});

// ================= FETCH DE DADOS =================
function loadTarefas() {
    fetch(`${API_BASE}/tarefas`)
        .then(res => res.json())
        .then(tarefas => {
            renderKanban(tarefas);
        });
}

function loadOptions() {
    // Carregar Projetos
    fetch(`${API_BASE}/projetos`)
        .then(res => res.json())
        .then(projetos => {
            const select = document.getElementById('projetoSelect');
            select.innerHTML = '<option value="">Selecione...</option>';
            projetos.forEach(p => select.innerHTML += `<option value="${p.idProjeto}">${p.nome}</option>`);
        });

    // Carregar Desenvolvedores
    fetch(`${API_BASE}/desenvolvedores`)
        .then(res => res.json())
        .then(devs => {
            const select = document.getElementById('devSelect');
            select.innerHTML = '<option value="">Não atribuído</option>';
            devs.forEach(d => select.innerHTML += `<option value="${d.idDesenvolvedor}">${d.nome} (${d.nivel})</option>`);
        });
}

// ================= RENDERIZAÇÃO =================
function renderKanban(tarefas) {
    const listTodo = document.querySelector('#TODO .task-list');
    const listInProgress = document.querySelector('#IN_PROGRESS .task-list');
    const listDone = document.querySelector('#DONE .task-list');

    // Limpar containers
    listTodo.innerHTML = '';
    listInProgress.innerHTML = '';
    listDone.innerHTML = '';

    let cTodo = 0, cInProg = 0, cDone = 0;

    tarefas.forEach(t => {
        const card = createCard(t);
        if (t.status === 'TODO') { listTodo.appendChild(card); cTodo++; }
        else if (t.status === 'IN_PROGRESS') { listInProgress.appendChild(card); cInProg++; }
        else if (t.status === 'DONE') { listDone.appendChild(card); cDone++; }
    });

    document.getElementById('count-TODO').innerText = cTodo;
    document.getElementById('count-IN_PROGRESS').innerText = cInProg;
    document.getElementById('count-DONE').innerText = cDone;
}

function createCard(tarefa) {
    const div = document.createElement('div');
    div.className = 'task-card';
    div.draggable = true;
    div.id = `task-${tarefa.idTarefa}`;

    // Drag events
    div.addEventListener('dragstart', dragStart);

    const projName = tarefa.projeto ? tarefa.projeto.nome : 'Sem Projeto';
    const devName = tarefa.desenvolvedor ? tarefa.desenvolvedor.nome : 'Não atribuído';

    div.innerHTML = `
        <div class="task-project-badge">${projName}</div>
        <div class="task-title">${tarefa.titulo}</div>
        <div class="task-dev">👤 ${devName}</div>
        <div style="margin-top:10px; text-align:right;">
             <button class="btn" style="padding: 2px 6px; font-size:10px; color:#dc3545" onclick="deleteTarefa(${tarefa.idTarefa})">✖</button>
        </div>
    `;
    return div;
}

// ================= DRAG AND DROP =================
function dragStart(e) {
    e.dataTransfer.setData('text/plain', e.target.id);
}

function allowDrop(e) {
    e.preventDefault();
}

function drop(e, newStatus) {
    e.preventDefault();
    const idAttr = e.dataTransfer.getData('text/plain'); // ex: task-5
    const element = document.getElementById(idAttr);
    if (!element) return;

    const targetList = document.querySelector(`#${newStatus} .task-list`);
    targetList.appendChild(element); // Movimenta no DOM visualmente

    const idTarefa = idAttr.split('-')[1];
    updateTaskStatus(idTarefa, newStatus);
}

function updateTaskStatus(idTarefa, newStatus) {
    // Chamada API para atualizar status
    fetch(`${API_BASE}/tarefas/${idTarefa}/status`, {
        method: 'PATCH',
        headers: { 'Content-Type': 'application/json' },
        body: JSON.stringify({ status: newStatus })
    }).then(res => {
        if (!res.ok) alert('Erro ao atualizar status.');
        loadTarefas(); // Recarrega os contadores
    });
}

// ================= MODAL E FORMS =================
function openTaskModal() { document.getElementById('taskModal').style.display = 'flex'; }
function closeTaskModal() {
    document.getElementById('taskModal').style.display = 'none';
    document.getElementById('taskForm').reset();
}

function saveTarefa() {
    const idProj = document.getElementById('projetoSelect').value;
    const idDev = document.getElementById('devSelect').value;

    // O backend espera o objeto Projeto e Desenvolvedor com ID
    const payload = {
        titulo: document.getElementById('titulo').value,
        descricao: document.getElementById('descricao').value,
        projeto: { idProjeto: idProj },
        status: idDev ? 'IN_PROGRESS' : 'TODO' // Regra de negócio simples no front
    };

    if (idDev) {
        payload.desenvolvedor = { idDesenvolvedor: idDev };
    }

    fetch(`${API_BASE}/tarefas`, {
        method: 'POST',
        headers: { 'Content-Type': 'application/json' },
        body: JSON.stringify(payload)
    }).then(res => {
        if (res.ok) {
            closeTaskModal();
            loadTarefas();
        } else {
            alert('Erro ao colar tarefa. Verifique as dependencias.');
        }
    });
}

function deleteTarefa(id) {
    if (confirm('Excluir tarefa permanentemente?')) {
        fetch(`${API_BASE}/tarefas/${id}`, { method: 'DELETE' })
            .then(() => loadTarefas());
    }
}
