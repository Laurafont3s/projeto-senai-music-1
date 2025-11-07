INSERT IGNORE INTO tb_album (ano_lancamento, genero_musica, quantidade_musicas, titulo_musica)
VALUES 
(1969, 'Rock Psicodélico', 120, 'The Dark Side of the Moon'),
(1982, 'Pop', 150, 'Thriller'),
(1991, 'Grunge', 110, 'Nevermind'),
(2000, 'Hip Hop', 130, 'The Marshall Mathers LP'),
(2015, 'Pop', 105, '25');

INSERT IGNORE INTO tb_artista (ano_estreia, genero_musical, nacionalidade_artista, nome_artista)
VALUES 
(1960, 'Rock', 'Britânica', 'The Beatles'),
(1980, 'Pop', 'Americana', 'Michael Jackson'),
(1990, 'Grunge', 'Americana', 'Nirvana'),
(2000, 'Hip Hop', 'Americana', 'Eminem'),
(2010, 'Pop', 'Britânica', 'Adele');

INSERT IGNORE INTO tb_musica (ano_lancamento, duracao_musica, genero_musica, titulo_musica)
VALUES 
(1973, 180, 'Rock Psicodélico', 'Time'),
(1982, 210, 'Pop', 'Billie Jean'),
(1991, 200, 'Grunge', 'Smells Like Teen Spirit'),
(2000, 190, 'Hip Hop', 'Stan'),
(2015, 220, 'Pop', 'Hello');