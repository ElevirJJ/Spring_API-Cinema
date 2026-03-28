Projeto prátco feito com Spring e uma novidade, com a utilização do docker, com docker compose para a subir a imagem do banco de dados MySQL.
Tema do projeto: Cinema.

E ele possui 2 regras de negocio, não pode criar uma mesma sesão e o filme dependendo da categoria, tem que ser maior de 18 anos.

json:

Sesão:

{
  "horario": "2026-02-10T20:20:03",
  "precoIngresso": 40.00,
  "categoria": "ROMANCE",
  "film": {
    "id": 1
  },
  "room": {
    "id": 1
  }
}


Flme:

{
  "titulo": "ana bele",
  "genero": "suspense",
  "duracao": 136,
  "classificacaoIndicativa": "18"
}


sala:

{
  "nome": "Sala IMAX",
  "capacidade": "150"
}

