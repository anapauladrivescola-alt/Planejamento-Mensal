package com.example.data

import com.example.model.ComponenteCurricular.LINGUA_PORTUGUESA
import com.example.model.HabilidadeBncc
import com.example.model.ParteDiversificada.*

internal object CurriculumSkillsLp {

    val skills: Map<String, HabilidadeBncc> = listOf(
        // 1º ano específicas
        HabilidadeBncc(
            "EF01LP01", LINGUA_PORTUGUESA, "Leitura/escuta (compartilhada e autônoma)",
            "Reconhecer que textos são lidos e escritos da esquerda para a direita e de cima para baixo da página.",
            "Protocolos de leitura"
        ),
        HabilidadeBncc(
            "EF01LP02", LINGUA_PORTUGUESA, "Escrita (compartilhada e autônoma)",
            "Escrever, espontaneamente ou por ditado, palavras e frases de forma alfabética – usando letras/grafemas que representem fonemas.",
            "Correspondência fonema-grafema", isProducaoTexto = true
        ),
        HabilidadeBncc(
            "EF01LP03", LINGUA_PORTUGUESA, "Escrita (compartilhada e autônoma)",
            "Observar escritas convencionais, comparando-as às suas produções escritas, percebendo semelhanças e diferenças.",
            "Construção do sistema alfabético / Convenções da escrita", isProducaoTexto = true
        ),
        HabilidadeBncc(
            "EF01LP04", LINGUA_PORTUGUESA, "Análise linguística/semiótica (Alfabetização)",
            "Distinguir as letras do alfabeto de outros sinais gráficos.",
            "Conhecimento do alfabeto do português do Brasil"
        ),
        HabilidadeBncc(
            "EF01LP05", LINGUA_PORTUGUESA, "Análise linguística/semiótica (Alfabetização)",
            "Reconhecer o sistema de escrita alfabética como representação dos sons da fala.",
            "Construção do sistema alfabético"
        ),
        HabilidadeBncc(
            "EF01LP06", LINGUA_PORTUGUESA, "Análise linguística/semiótica (Alfabetização)",
            "Segmentar oralmente palavras em sílabas.",
            "Construção do sistema alfabético e da ortografia"
        ),
        HabilidadeBncc(
            "EF01LP07", LINGUA_PORTUGUESA, "Análise linguística/semiótica (Alfabetização)",
            "Identificar fonemas e sua representação por letras.",
            "Construção do sistema alfabético e da ortografia"
        ),
        HabilidadeBncc(
            "EF01LP08", LINGUA_PORTUGUESA, "Análise linguística/semiótica (Alfabetização)",
            "Relacionar elementos sonoros (sílabas, fonemas, partes de palavras) com sua representação escrita.",
            "Construção do sistema alfabético e da ortografia"
        ),
        HabilidadeBncc(
            "EF01LP09", LINGUA_PORTUGUESA, "Análise linguística/semiótica (Alfabetização)",
            "Comparar palavras, identificando semelhanças e diferenças entre sons de sílabas iniciais.",
            "Construção do sistema alfabético e da ortografia"
        ),
        HabilidadeBncc(
            "EF01LP10", LINGUA_PORTUGUESA, "Análise linguística/semiótica (Alfabetização)",
            "Nomear as letras do alfabeto e recitá-lo na ordem das letras.",
            "Conhecimento do alfabeto do português do Brasil"
        ),
        HabilidadeBncc(
            "EF01LP11", LINGUA_PORTUGUESA, "Análise linguística/semiótica (Alfabetização)",
            "Conhecer, diferenciar e relacionar letras em formato imprensa e cursiva, maiúsculas e minúsculas.",
            "Conhecimento das diversas grafias do alfabeto / Acentuação"
        ),
        HabilidadeBncc(
            "EF01LP12", LINGUA_PORTUGUESA, "Análise linguística/semiótica (Alfabetização)",
            "Reconhecer a separação das palavras, na escrita, por espaços em branco.",
            "Segmentação de palavras / Classificação de palavras por número de sílabas"
        ),
        HabilidadeBncc(
            "EF01LP13", LINGUA_PORTUGUESA, "Análise linguística/semiótica (Alfabetização)",
            "Comparar palavras, identificando semelhanças e diferenças entre sons de sílabas mediais e finais.",
            "Construção do sistema alfabético"
        ),
        HabilidadeBncc(
            "EF01LP14", LINGUA_PORTUGUESA, "Análise linguística/semiótica (Alfabetização)",
            "Identificar outros sinais no texto além das letras, como pontos finais, de interrogação e exclamação e seus efeitos na entonação.",
            "Pontuação"
        ),
        HabilidadeBncc(
            "EF01LP15", LINGUA_PORTUGUESA, "Análise linguística/semiótica (Alfabetização)",
            "Agrupar palavras pelo critério de aproximação de significado (sinonímia) e separar palavras pelo critério de oposição de significado (antonímia).",
            "Sinonímia e antonímia / Morfologia / Pontuação"
        ),
        HabilidadeBncc(
            "EF01LP16", LINGUA_PORTUGUESA, "Leitura/escuta (compartilhada e autônoma)",
            "Ler e compreender, em colaboração com os colegas e com a ajuda do professor, quadras, quadrinhas, parlendas, trava-línguas, dentre outros gêneros do campo da vida cotidiana, considerando a situação comunicativa e o tema/assunto do texto e relacionando sua forma de organização à sua finalidade.",
            "Compreensão em leitura",
            partesDiversificadas = setOf(CULTURA_AFRO_INDIGENA_REGIONAL)
        ),
        HabilidadeBncc(
            "EF01LP17", LINGUA_PORTUGUESA, "Escrita (compartilhada e autônoma)",
            "Planejar e produzir, em colaboração com os colegas e com a ajuda do professor, listas, agendas, calendários, avisos, convites, receitas, instruções de montagem e legendas para álbuns, fotos ou ilustrações (digitais ou impressos), dentre outros gêneros do campo da vida cotidiana, considerando a situação comunicativa e o tema/assunto/finalidade do texto.",
            "Escrita autônoma e compartilhada", isProducaoTexto = true,
            partesDiversificadas = setOf(INOVACAO_TECNOLOGIA)
        ),
        HabilidadeBncc(
            "EF01LP18", LINGUA_PORTUGUESA, "Escrita (compartilhada e autônoma)",
            "Registrar, em colaboração com os colegas e com a ajuda do professor, cantigas, quadras, quadrinhas, parlendas, trava-línguas, dentre outros gêneros do campo da vida cotidiana, considerando a situação comunicativa e o tema/assunto/finalidade do texto.",
            "Escrita autônoma e compartilhada", isProducaoTexto = true,
            partesDiversificadas = setOf(CULTURA_AFRO_INDIGENA_REGIONAL)
        ),
        HabilidadeBncc(
            "EF01LP19", LINGUA_PORTUGUESA, "Oralidade",
            "Recitar parlendas, quadras, quadrinhas, trava-línguas, com entonação adequada e observando as rimas.",
            "Produção de texto oral",
            partesDiversificadas = setOf(CULTURA_AFRO_INDIGENA_REGIONAL)
        ),
        HabilidadeBncc(
            "EF01LP20", LINGUA_PORTUGUESA, "Análise linguística/semiótica (Alfabetização)",
            "Identificar e reproduzir, em listas, agendas, calendários, regras, avisos, convites, receitas, instruções de montagem e legendas para álbuns, fotos ou ilustrações (digitais ou impressos), a formatação e diagramação específica de cada um desses gêneros.",
            "Forma de composição do texto",
            partesDiversificadas = setOf(INOVACAO_TECNOLOGIA, CULTURA_DE_PAZ)
        ),
        HabilidadeBncc(
            "EF01LP21", LINGUA_PORTUGUESA, "Escrita (compartilhada e autônoma)",
            "Escrever, em colaboração com os colegas e com a ajuda do professor, listas de regras e regulamentos que organizam a vida na comunidade escolar, dentre outros gêneros do campo da atuação cidadã, considerando a situação comunicativa e o tema/assunto do texto.",
            "Escrita compartilhada", isProducaoTexto = true,
            partesDiversificadas = setOf(CULTURA_DE_PAZ)
        ),
        HabilidadeBncc(
            "EF01LP22", LINGUA_PORTUGUESA, "Escrita (compartilhada e autônoma)",
            "Planejar e produzir, em colaboração com os colegas e com a ajuda do professor, diagramas, entrevistas, curiosidades, dentre outros gêneros do campo investigativo, digitais ou impressos, considerando a situação comunicativa e o tema/assunto/finalidade do texto.",
            "Produção de textos", isProducaoTexto = true,
            partesDiversificadas = setOf(INOVACAO_TECNOLOGIA)
        ),
        HabilidadeBncc(
            "EF01LP23", LINGUA_PORTUGUESA, "Oralidade",
            "Planejar e produzir, em colaboração com os colegas e com a ajuda do professor, entrevistas, curiosidades, dentre outros gêneros do campo investigativo, que possam ser repassados oralmente por meio de ferramentas digitais, em áudio ou vídeo, considerando a situação comunicativa e o tema/assunto/finalidade do texto.",
            "Planejamento de texto oral / Exposição oral",
            partesDiversificadas = setOf(INOVACAO_TECNOLOGIA)
        ),
        HabilidadeBncc(
            "EF01LP24", LINGUA_PORTUGUESA, "Análise linguística/semiótica (Alfabetização)",
            "Identificar e reproduzir, em enunciados de tarefas escolares, diagramas, entrevistas, curiosidades, digitais ou impressos, a formatação e diagramação específica de cada um desses gêneros, inclusive em suas versões orais.",
            "Forma de composição dos textos / Adequação do texto às normas de escrita",
            partesDiversificadas = setOf(INOVACAO_TECNOLOGIA)
        ),
        HabilidadeBncc(
            "EF01LP25", LINGUA_PORTUGUESA, "Escrita (compartilhada e autônoma)",
            "Produzir, tendo o professor como escriba, recontagens de histórias lidas pelo professor, histórias imaginadas ou baseadas em livros de imagens, observando a forma de composição de textos narrativos (personagens, enredo, tempo e espaço).",
            "Escrita autônoma e compartilhada", isProducaoTexto = true
        ),
        HabilidadeBncc(
            "EF01LP26", LINGUA_PORTUGUESA, "Análise linguística/semiótica (Alfabetização)",
            "Identificar elementos de uma narrativa lida ou escutada, incluindo personagens, enredo, tempo e espaço.",
            "Formas de composição de narrativas"
        ),

        // 2º ano específicas
        HabilidadeBncc(
            "EF02LP01", LINGUA_PORTUGUESA, "Escrita (compartilhada e autônoma)",
            "Utilizar, ao produzir o texto, grafia correta de palavras conhecidas ou com estruturas silábicas já dominadas, letras maiúsculas em início de frases e em substantivos próprios, segmentação entre as palavras, ponto final, ponto de interrogação e ponto de exclamação.",
            "Construção do sistema alfabético / Convenções da escrita", isProducaoTexto = true
        ),
        HabilidadeBncc(
            "EF02LP02", LINGUA_PORTUGUESA, "Análise linguística/semiótica (Alfabetização)",
            "Segmentar palavras em sílabas e remover e substituir sílabas iniciais, mediais ou finais para criar novas palavras.",
            "Construção do sistema alfabético e da ortografia"
        ),
        HabilidadeBncc(
            "EF02LP03", LINGUA_PORTUGUESA, "Análise linguística/semiótica (Alfabetização)",
            "Ler e escrever palavras com correspondências regulares diretas entre letras e fonemas (f, v, t, d, p, b) e correspondências regulares contextuais (c e q; e e o, em posição átona em final de palavra).",
            "Construção do sistema alfabético e da ortografia"
        ),
        HabilidadeBncc(
            "EF02LP04", LINGUA_PORTUGUESA, "Análise linguística/semiótica (Alfabetização)",
            "Ler e escrever corretamente palavras com sílabas CV, V, CVC, CCV, identificando que existem vogais em todas as sílabas.",
            "Construção do sistema alfabético e da ortografia"
        ),
        HabilidadeBncc(
            "EF02LP05", LINGUA_PORTUGUESA, "Análise linguística/semiótica (Alfabetização)",
            "Ler e escrever corretamente palavras com marcas de nasalidade (til, m, n).",
            "Construção do sistema alfabético e da ortografia"
        ),
        HabilidadeBncc(
            "EF02LP06", LINGUA_PORTUGUESA, "Análise linguística/semiótica (Alfabetização)",
            "Perceber o princípio acrofônico que opera nos nomes das letras do alfabeto.",
            "Conhecimento das diversas grafias do alfabeto / Acentuação"
        ),
        HabilidadeBncc(
            "EF02LP07", LINGUA_PORTUGUESA, "Análise linguística/semiótica (Alfabetização)",
            "Escrever palavras, frases, textos curtos nas formas imprensa e cursiva.",
            "Conhecimento das diversas grafias do alfabeto / Acentuação"
        ),
        HabilidadeBncc(
            "EF02LP08", LINGUA_PORTUGUESA, "Análise linguística/semiótica (Alfabetização)",
            "Segmentar corretamente as palavras ao escrever frases e textos.",
            "Segmentação de palavras / Classificação de palavras por número de sílabas"
        ),
        HabilidadeBncc(
            "EF02LP09", LINGUA_PORTUGUESA, "Análise linguística/semiótica (Alfabetização)",
            "Usar adequadamente ponto final, ponto de interrogação e ponto de exclamação.",
            "Pontuação"
        ),
        HabilidadeBncc(
            "EF02LP10", LINGUA_PORTUGUESA, "Análise linguística/semiótica (Alfabetização)",
            "Identificar sinônimos de palavras de texto lido, determinando a diferença de sentido entre eles, e formar antônimos de palavras encontradas em texto lido pelo acréscimo do prefixo de negação in-/im-.",
            "Sinonímia e antonímia / Morfologia / Pontuação"
        ),
        HabilidadeBncc(
            "EF02LP11", LINGUA_PORTUGUESA, "Análise linguística/semiótica (Alfabetização)",
            "Formar o aumentativo e o diminutivo de palavras com os sufixos -ão e -inho/-zinho.",
            "Morfologia"
        ),
        HabilidadeBncc(
            "EF02LP12", LINGUA_PORTUGUESA, "Leitura/escuta (compartilhada e autônoma)",
            "Ler e compreender com certa autonomia cantigas, letras de canção, dentre outros gêneros do campo da vida cotidiana, considerando a situação comunicativa e o tema/assunto do texto e relacionando sua forma de organização à sua finalidade.",
            "Compreensão em leitura",
            partesDiversificadas = setOf(CULTURA_AFRO_INDIGENA_REGIONAL)
        ),
        HabilidadeBncc(
            "EF02LP13", LINGUA_PORTUGUESA, "Escrita (compartilhada e autônoma)",
            "Planejar e produzir bilhetes e cartas, em meio impresso e/ou digital, dentre outros gêneros do campo da vida cotidiana, considerando a situação comunicativa e o tema/assunto/finalidade do texto.",
            "Escrita autônoma e compartilhada", isProducaoTexto = true,
            partesDiversificadas = setOf(INOVACAO_TECNOLOGIA, CULTURA_DE_PAZ)
        ),
        HabilidadeBncc(
            "EF02LP14", LINGUA_PORTUGUESA, "Escrita (compartilhada e autônoma)",
            "Planejar e produzir pequenos relatos de observação de processos, de fatos, de experiências pessoais, mantendo as características do gênero, considerando a situação comunicativa e o tema/assunto do texto.",
            "Escrita autônoma e compartilhada", isProducaoTexto = true
        ),
        HabilidadeBncc(
            "EF02LP15", LINGUA_PORTUGUESA, "Oralidade",
            "Cantar cantigas e canções, obedecendo ao ritmo e à melodia.",
            "Produção de texto oral",
            partesDiversificadas = setOf(CULTURA_AFRO_INDIGENA_REGIONAL)
        ),
        HabilidadeBncc(
            "EF02LP16", LINGUA_PORTUGUESA, "Análise linguística/semiótica (Alfabetização)",
            "Identificar e reproduzir, em bilhetes, recados, avisos, cartas, e-mails, receitas (modo de fazer), relatos (digitais ou impressos), a formatação e diagramação específica de cada um desses gêneros.",
            "Forma de composição do texto",
            partesDiversificadas = setOf(INOVACAO_TECNOLOGIA)
        ),
        HabilidadeBncc(
            "EF02LP17", LINGUA_PORTUGUESA, "Análise linguística/semiótica (Alfabetização)",
            "Identificar e reproduzir, em relatos de experiências pessoais, a sequência dos fatos, utilizando expressões que marquem a passagem do tempo (“antes”, “depois”, “ontem”, “hoje”, “amanhã”, “outro dia”, “antigamente”, “há muito tempo” etc.), e o nível de informatividade necessário.",
            "Forma de composição do texto"
        ),
        HabilidadeBncc(
            "EF02LP18", LINGUA_PORTUGUESA, "Escrita (compartilhada e autônoma)",
            "Planejar e produzir cartazes e folhetos para divulgar eventos da escola ou da comunidade, utilizando linguagem persuasiva e elementos textuais e visuais (tamanho da letra, leiaute, imagens) adequados ao gênero, considerando a situação comunicativa e o tema/assunto do texto.",
            "Escrita compartilhada", isProducaoTexto = true,
            partesDiversificadas = setOf(CULTURA_DE_PAZ, EDUCACAO_AMBIENTAL_PATRIMONIAL)
        ),
        HabilidadeBncc(
            "EF02LP19", LINGUA_PORTUGUESA, "Oralidade",
            "Planejar e produzir, em colaboração com os colegas e com a ajuda do professor, notícias curtas para público infantil, para compor jornal falado que possa ser repassado oralmente ou em meio digital, em áudio ou vídeo, dentre outros gêneros do campo jornalístico, considerando a situação comunicativa e o tema/assunto do texto.",
            "Produção de texto oral",
            partesDiversificadas = setOf(INOVACAO_TECNOLOGIA)
        ),
        HabilidadeBncc(
            "EF02LP20", LINGUA_PORTUGUESA, "Leitura/escuta (compartilhada e autônoma)",
            "Reconhecer a função de textos utilizados para apresentar informações coletadas em atividades de pesquisa (enquetes, pequenas entrevistas, registros de experimentações).",
            "Imagens analíticas em textos",
            partesDiversificadas = setOf(INOVACAO_TECNOLOGIA)
        ),
        HabilidadeBncc(
            "EF02LP21", LINGUA_PORTUGUESA, "Leitura/escuta (compartilhada e autônoma)",
            "Explorar, com a mediação do professor, textos informativos de diferentes ambientes digitais de pesquisa, conhecendo suas possibilidades.",
            "Pesquisa",
            partesDiversificadas = setOf(INOVACAO_TECNOLOGIA)
        ),
        HabilidadeBncc(
            "EF02LP22", LINGUA_PORTUGUESA, "Escrita (compartilhada e autônoma)",
            "Planejar e produzir, em colaboração com os colegas e com a ajuda do professor, pequenos relatos de experimentos, entrevistas, verbetes de enciclopédia infantil, dentre outros gêneros do campo investigativo, digitais ou impressos, considerando a situação comunicativa e o tema/assunto/finalidade do texto.",
            "Produção de textos", isProducaoTexto = true,
            partesDiversificadas = setOf(INOVACAO_TECNOLOGIA)
        ),
        HabilidadeBncc(
            "EF02LP23", LINGUA_PORTUGUESA, "Escrita (compartilhada e autônoma)",
            "Planejar e produzir, com certa autonomia, pequenos registros de observação de resultados de pesquisa, coerentes com um tema investigado.",
            "Escrita autônoma", isProducaoTexto = true
        ),
        HabilidadeBncc(
            "EF02LP24", LINGUA_PORTUGUESA, "Oralidade",
            "Planejar e produzir, em colaboração com os colegas e com a ajuda do professor, relatos de experimentos, registros de observação, entrevistas, dentre outros gêneros do campo investigativo, que possam ser repassados oralmente por meio de ferramentas digitais, em áudio ou vídeo, considerando a situação comunicativa e o tema/assunto/finalidade do texto.",
            "Planejamento de texto oral / Exposição oral",
            partesDiversificadas = setOf(INOVACAO_TECNOLOGIA)
        ),
        HabilidadeBncc(
            "EF02LP25", LINGUA_PORTUGUESA, "Análise linguística/semiótica (Alfabetização)",
            "Identificar e reproduzir, em relatos de experimentos, entrevistas, verbetes de enciclopédia infantil, digitais ou impressos, a formatação e diagramação específica de cada um desses gêneros, inclusive em suas versões orais.",
            "Forma de composição dos textos / Adequação do texto às normas de escrita",
            partesDiversificadas = setOf(INOVACAO_TECNOLOGIA)
        ),
        HabilidadeBncc(
            "EF02LP26", LINGUA_PORTUGUESA, "Leitura/escuta (compartilhada e autônoma)",
            "Ler e compreender, com certa autonomia, textos literários, de gêneros variados, desenvolvendo o gosto pela leitura.",
            "Formação do leitor literário"
        ),
        HabilidadeBncc(
            "EF02LP27", LINGUA_PORTUGUESA, "Escrita (compartilhada e autônoma)",
            "Reescrever textos narrativos literários lidos pelo professor.",
            "Escrita autônoma e compartilhada", isProducaoTexto = true
        ),
        HabilidadeBncc(
            "EF02LP28", LINGUA_PORTUGUESA, "Análise linguística/semiótica (Alfabetização)",
            "Reconhecer o conflito gerador de uma narrativa ficcional e sua resolução, além de palavras, expressões e frases que caracterizam personagens e ambientes.",
            "Formas de composição de narrativas"
        ),
        HabilidadeBncc(
            "EF02LP29", LINGUA_PORTUGUESA, "Análise linguística/semiótica (Alfabetização)",
            "Observar, em poemas visuais, o formato do texto na página, as ilustrações e outros efeitos visuais.",
            "Formas de composição de textos poéticos visuais"
        ),

        // 3º ano específicas
        HabilidadeBncc(
            "EF03LP01", LINGUA_PORTUGUESA, "Análise linguística/semiótica (Ortografização)",
            "Ler e escrever palavras com correspondências regulares contextuais entre grafemas e fonemas – c/qu; g/gu; r/rr; s/ss; o (e não u) e e (e não i) em sílaba átona em final de palavra – e com marcas de nasalidade (til, m, n).",
            "Construção do sistema alfabético e da ortografia"
        ),
        HabilidadeBncc(
            "EF03LP02", LINGUA_PORTUGUESA, "Análise linguística/semiótica (Ortografização)",
            "Ler e escrever corretamente palavras com sílabas CV, V, CVC, CCV, VC, VV, CVV, identificando que existem vogais em todas as sílabas.",
            "Construção do sistema alfabético e da ortografia"
        ),
        HabilidadeBncc(
            "EF03LP03", LINGUA_PORTUGUESA, "Análise linguística/semiótica (Ortografização)",
            "Ler e escrever corretamente palavras com os dígrafos lh, nh, ch.",
            "Construção do sistema alfabético e da ortografia"
        ),
        HabilidadeBncc(
            "EF03LP04", LINGUA_PORTUGUESA, "Análise linguística/semiótica (Ortografização)",
            "Usar acento gráfico (agudo ou circunflexo) em monossílabos tônicos terminados em a, e, o e em palavras oxítonas terminadas em a, e, o, seguidas ou não de s.",
            "Conhecimento das diversas grafias do alfabeto / Acentuação"
        ),
        HabilidadeBncc(
            "EF03LP05", LINGUA_PORTUGUESA, "Análise linguística/semiótica (Ortografização)",
            "Identificar o número de sílabas de palavras, classificando-as em monossílabas, dissílabas, trissílabas e polissílabas.",
            "Segmentação de palavras / Classificação de palavras por número de sílabas"
        ),
        HabilidadeBncc(
            "EF03LP06", LINGUA_PORTUGUESA, "Análise linguística/semiótica (Ortografização)",
            "Identificar a sílaba tônica em palavras, classificando-as em oxítonas, paroxítonas e proparoxítonas.",
            "Construção do sistema alfabético"
        ),
        HabilidadeBncc(
            "EF03LP07", LINGUA_PORTUGUESA, "Análise linguística/semiótica (Ortografização)",
            "Identificar a função na leitura e usar na escrita ponto final, ponto de interrogação, ponto de exclamação e, em diálogos (discurso direto), dois-pontos e travessão.",
            "Pontuação"
        ),
        HabilidadeBncc(
            "EF03LP08", LINGUA_PORTUGUESA, "Análise linguística/semiótica (Ortografização)",
            "Identificar e diferenciar, em textos, substantivos e verbos e suas funções na oração: agente, ação, objeto da ação.",
            "Morfologia"
        ),
        HabilidadeBncc(
            "EF03LP09", LINGUA_PORTUGUESA, "Análise linguística/semiótica (Ortografização)",
            "Identificar, em textos, adjetivos e sua função de atribuição de propriedades aos substantivos.",
            "Morfossintaxe"
        ),
        HabilidadeBncc(
            "EF03LP10", LINGUA_PORTUGUESA, "Análise linguística/semiótica (Ortografização)",
            "Reconhecer prefixos e sufixos produtivos na formação de palavras derivadas de substantivos, de adjetivos e de verbos, utilizando-os para compreender palavras e para formar novas palavras.",
            "Morfologia"
        ),
        HabilidadeBncc(
            "EF03LP11", LINGUA_PORTUGUESA, "Leitura/escuta (compartilhada e autônoma)",
            "Ler e compreender, com autonomia, textos injuntivos instrucionais (receitas, instruções de montagem etc.), com a estrutura própria desses textos (verbos imperativos, indicação de passos a ser seguidos) e mesclando palavras, imagens e recursos gráfico-visuais, considerando a situação comunicativa e o tema/assunto do texto.",
            "Compreensão em leitura"
        ),
        HabilidadeBncc(
            "EF03LP12", LINGUA_PORTUGUESA, "Leitura/escuta (compartilhada e autônoma)",
            "Ler e compreender, com autonomia, cartas pessoais e diários, com expressão de sentimentos e opiniões, dentre outros gêneros do campo da vida cotidiana, de acordo com as convenções do gênero carta e considerando a situação comunicativa e o tema/assunto do texto.",
            "Compreensão em leitura",
            partesDiversificadas = setOf(CULTURA_DE_PAZ)
        ),
        HabilidadeBncc(
            "EF03LP13", LINGUA_PORTUGUESA, "Produção de textos (escrita compartilhada e autônoma)",
            "Planejar e produzir cartas pessoais e diários, com expressão de sentimentos e opiniões, dentre outros gêneros do campo da vida cotidiana, de acordo com as convenções dos gêneros carta e diário e considerando a situação comunicativa e o tema/assunto do texto.",
            "Escrita colaborativa", isProducaoTexto = true,
            partesDiversificadas = setOf(CULTURA_DE_PAZ)
        ),
        HabilidadeBncc(
            "EF03LP14", LINGUA_PORTUGUESA, "Escrita (compartilhada e autônoma)",
            "Planejar e produzir textos injuntivos instrucionais, com a estrutura própria desses textos (verbos imperativos, indicação de passos a ser seguidos) e mesclando palavras, imagens e recursos gráfico-visuais, considerando a situação comunicativa e o tema/assunto do texto.",
            "Escrita colaborativa", isProducaoTexto = true
        ),
        HabilidadeBncc(
            "EF03LP15", LINGUA_PORTUGUESA, "Oralidade",
            "Assistir, em vídeo digital, a programa de culinária infantil e, a partir dele, planejar e produzir receitas em áudio ou vídeo.",
            "Produção de texto oral",
            partesDiversificadas = setOf(INOVACAO_TECNOLOGIA)
        ),
        HabilidadeBncc(
            "EF03LP16", LINGUA_PORTUGUESA, "Análise linguística/semiótica (Ortografização)",
            "Identificar e reproduzir, em textos injuntivos instrucionais (receitas, instruções de montagem, digitais ou impressos), a formatação própria desses textos (verbos imperativos, indicação de passos a ser seguidos) e a diagramação específica dos textos desses gêneros (lista de ingredientes ou materiais e instruções de execução – \"modo de fazer\").",
            "Forma de composição do texto",
            partesDiversificadas = setOf(INOVACAO_TECNOLOGIA)
        ),
        HabilidadeBncc(
            "EF03LP17", LINGUA_PORTUGUESA, "Análise linguística/semiótica (Ortografização)",
            "Identificar e reproduzir, em gêneros epistolares e diários, a formatação própria desses textos (relatos de acontecimentos, expressão de vivências, emoções, opiniões ou críticas) e a diagramação específica dos textos desses gêneros (data, saudação, corpo do texto, despedida, assinatura).",
            "Forma de composição do texto"
        ),
        HabilidadeBncc(
            "EF03LP18", LINGUA_PORTUGUESA, "Leitura/escuta (compartilhada e autônoma)",
            "Ler e compreender, com autonomia, cartas dirigidas a veículos da mídia impressa ou digital (cartas de leitor e de reclamação a jornais, revistas) e notícias, dentre outros gêneros do campo jornalístico, de acordo com as convenções do gênero carta e considerando a situação comunicativa e o tema/assunto do texto.",
            "Compreensão em leitura",
            partesDiversificadas = setOf(INOVACAO_TECNOLOGIA, CULTURA_DE_PAZ)
        ),
        HabilidadeBncc(
            "EF03LP19", LINGUA_PORTUGUESA, "Leitura/escuta (compartilhada e autônoma)",
            "Identificar e discutir o propósito do uso de recursos de persuasão (cores, imagens, escolha de palavras, jogo de palavras, tamanho de letras) em textos publicitários e de propaganda, como elementos de convencimento.",
            "Compreensão em leitura",
            partesDiversificadas = setOf(INOVACAO_TECNOLOGIA)
        ),
        HabilidadeBncc(
            "EF03LP20", LINGUA_PORTUGUESA, "Produção de textos (escrita compartilhada e autônoma)",
            "Produzir cartas dirigidas a veículos da mídia impressa ou digital (cartas do leitor ou de reclamação a jornais ou revistas), dentre outros gêneros do campo político-cidadão, com opiniões e críticas, de acordo com as convenções do gênero carta e considerando a situação comunicativa e o tema/assunto do texto.",
            "Escrita colaborativa", isProducaoTexto = true,
            partesDiversificadas = setOf(CULTURA_DE_PAZ, EDUCACAO_AMBIENTAL_PATRIMONIAL)
        ),
        HabilidadeBncc(
            "EF03LP21", LINGUA_PORTUGUESA, "Produção de textos (escrita compartilhada e autônoma)",
            "Produzir anúncios publicitários, textos de campanhas de conscientização destinados ao público infantil, observando os recursos de persuasão utilizados nos textos publicitários e de propaganda (cores, imagens, slogan, escolha de palavras, jogo de palavras, tamanho e tipo de letras, diagramação).",
            "Escrita colaborativa", isProducaoTexto = true,
            partesDiversificadas = setOf(CULTURA_DE_PAZ, EDUCACAO_AMBIENTAL_PATRIMONIAL)
        ),
        HabilidadeBncc(
            "EF03LP22", LINGUA_PORTUGUESA, "Oralidade",
            "Planejar e produzir, em colaboração com os colegas, telejornal para público infantil com algumas notícias e textos de campanhas que possam ser repassados oralmente ou em meio digital, em áudio ou vídeo, considerando a situação comunicativa, a organização específica da fala nesses gêneros e o tema/assunto/finalidade dos textos.",
            "Planejamento e produção de texto",
            partesDiversificadas = setOf(INOVACAO_TECNOLOGIA)
        ),
        HabilidadeBncc(
            "EF03LP23", LINGUA_PORTUGUESA, "Análise linguística/semiótica (Ortografização)",
            "Analisar o uso de adjetivos em cartas dirigidas a veículos da mídia impressa ou digital (cartas do leitor ou de reclamação a jornais ou revistas), digitais ou impressas.",
            "Forma de composição do texto"
        ),
        HabilidadeBncc(
            "EF03LP24", LINGUA_PORTUGUESA, "Leitura/escuta (compartilhada e autônoma)",
            "Ler/ouvir e compreender, com autonomia, relatos de observações e de pesquisas em fontes de informações, considerando a situação comunicativa e o tema/assunto do texto.",
            "Compreensão em leitura"
        ),
        HabilidadeBncc(
            "EF03LP25", LINGUA_PORTUGUESA, "Produção de textos (escrita compartilhada e autônoma)",
            "Planejar e produzir textos para apresentar resultados de observações e de pesquisas em fontes de informações, incluindo, quando pertinente, imagens, diagramas e gráficos ou tabelas simples, considerando a situação comunicativa e o tema/assunto do texto.",
            "Produção de textos", isProducaoTexto = true,
            partesDiversificadas = setOf(INOVACAO_TECNOLOGIA)
        ),
        HabilidadeBncc(
            "EF03LP26", LINGUA_PORTUGUESA, "Análise linguística/semiótica (Ortografização)",
            "Identificar e reproduzir, em relatórios de observação e pesquisa, a formatação e diagramação específica desses gêneros (passos ou listas de itens, tabelas, ilustrações, gráficos, resumo dos resultados), inclusive em suas versões orais.",
            "Forma de composição dos textos",
            partesDiversificadas = setOf(INOVACAO_TECNOLOGIA)
        ),
        HabilidadeBncc(
            "EF03LP27", LINGUA_PORTUGUESA, "Oralidade",
            "Recitar cordel e cantar repentes e emboladas, observando as rimas e obedecendo ao ritmo e à melodia.",
            "Performances orais",
            partesDiversificadas = setOf(CULTURA_AFRO_INDIGENA_REGIONAL)
        ),

        // 4º ano específicas
        HabilidadeBncc(
            "EF04LP01", LINGUA_PORTUGUESA, "Análise linguística/semiótica (Ortografização)",
            "Grafar palavras utilizando regras de correspondência fonema-grafema regulares diretas e contextuais.",
            "Construção do sistema alfabético e da ortografia"
        ),
        HabilidadeBncc(
            "EF04LP02", LINGUA_PORTUGUESA, "Análise linguística/semiótica (Ortografização)",
            "Ler e escrever, corretamente, palavras com sílabas VV e CVV em casos nos quais a combinação VV (ditongo) é reduzida na língua oral (ai, ei, ou).",
            "Construção do sistema alfabético e da ortografia"
        ),
        HabilidadeBncc(
            "EF04LP03", LINGUA_PORTUGUESA, "Análise linguística/semiótica (Ortografização)",
            "Localizar palavras no dicionário para esclarecer significados, reconhecendo o significado mais plausível para o contexto que deu origem à consulta.",
            "Conhecimento do alfabeto do português do Brasil / Ordem alfabética / Polissemia"
        ),
        HabilidadeBncc(
            "EF04LP04", LINGUA_PORTUGUESA, "Análise linguística/semiótica (Ortografização)",
            "Usar acento gráfico (agudo ou circunflexo) em paroxítonas terminadas em -i(s), -l, -r, -ão(s).",
            "Conhecimento das diversas grafias do alfabeto / Acentuação"
        ),
        HabilidadeBncc(
            "EF04LP05", LINGUA_PORTUGUESA, "Análise linguística/semiótica (Ortografização)",
            "Identificar a função na leitura e usar, adequadamente, na escrita ponto final, de interrogação, de exclamação, dois-pontos e travessão em diálogos (discurso direto), vírgula em enumerações e em separação de vocativo e de aposto.",
            "Pontuação"
        ),
        HabilidadeBncc(
            "EF04LP06", LINGUA_PORTUGUESA, "Análise linguística/semiótica (Ortografização)",
            "Identificar em textos e usar na produção textual a concordância entre substantivo ou pronome pessoal e verbo (concordância verbal).",
            "Morfologia / Morfossintaxe"
        ),
        HabilidadeBncc(
            "EF04LP07", LINGUA_PORTUGUESA, "Análise linguística/semiótica (Ortografização)",
            "Identificar em textos e usar na produção textual a concordância entre artigo, substantivo e adjetivo (concordância no grupo nominal).",
            "Morfossintaxe"
        ),
        HabilidadeBncc(
            "EF04LP08", LINGUA_PORTUGUESA, "Análise linguística/semiótica (Ortografização)",
            "Reconhecer e grafar, corretamente, palavras derivadas com os sufixos -agem, -oso, -eza, -izar/-isar (regulares morfológicas).",
            "Morfologia"
        ),
        HabilidadeBncc(
            "EF04LP09", LINGUA_PORTUGUESA, "Leitura/escuta (compartilhada e autônoma)",
            "Ler e compreender, com autonomia, boletos, faturas e carnês, dentre outros gêneros do campo da vida cotidiana, de acordo com as convenções do gênero (campos, itens elencados, medidas de consumo, código de barras) e considerando a situação comunicativa e a finalidade do texto.",
            "Compreensão em leitura",
            partesDiversificadas = setOf(EDUCACAO_AMBIENTAL_PATRIMONIAL)
        ),
        HabilidadeBncc(
            "EF04LP10", LINGUA_PORTUGUESA, "Leitura/escuta (compartilhada e autônoma)",
            "Ler e compreender, com autonomia, cartas pessoais de reclamação, dentre outros gêneros do campo da vida cotidiana, de acordo com as convenções do gênero carta e considerando a situação comunicativa e o tema/assunto/finalidade do texto.",
            "Compreensão em leitura",
            partesDiversificadas = setOf(CULTURA_DE_PAZ)
        ),
        HabilidadeBncc(
            "EF04LP11", LINGUA_PORTUGUESA, "Produção de textos (escrita compartilhada e autônoma)",
            "Planejar e produzir, com autonomia, cartas pessoais de reclamação, dentre outros gêneros do campo da vida cotidiana, de acordo com as convenções do gênero carta e com a estrutura própria desses textos (problema, opinião, argumentos), considerando a situação comunicativa e o tema/assunto/finalidade do texto.",
            "Escrita colaborativa", isProducaoTexto = true,
            partesDiversificadas = setOf(CULTURA_DE_PAZ)
        ),
        HabilidadeBncc(
            "EF04LP12", LINGUA_PORTUGUESA, "Oralidade",
            "Assistir, em vídeo digital, a programa infantil com instruções de montagem, de jogos e brincadeiras e, a partir dele, planejar e produzir tutoriais em áudio ou vídeo.",
            "Produção de texto oral",
            partesDiversificadas = setOf(INOVACAO_TECNOLOGIA)
        ),
        HabilidadeBncc(
            "EF04LP13", LINGUA_PORTUGUESA, "Análise linguística/semiótica (Ortografização)",
            "Identificar e reproduzir, em textos injuntivos instrucionais (instruções de jogos digitais ou impressos), a formatação própria desses textos (verbos imperativos, indicação de passos a ser seguidos) e formato específico dos textos orais ou escritos desses gêneros (lista/apresentação de materiais e instruções/passos de jogo).",
            "Forma de composição do texto",
            partesDiversificadas = setOf(INOVACAO_TECNOLOGIA)
        ),
        HabilidadeBncc(
            "EF04LP14", LINGUA_PORTUGUESA, "Leitura/escuta (compartilhada e autônoma)",
            "Identificar, em notícias, fatos, participantes, local e momento/tempo da ocorrência do fato noticiado.",
            "Compreensão em leitura"
        ),
        HabilidadeBncc(
            "EF04LP15", LINGUA_PORTUGUESA, "Leitura/escuta (compartilhada e autônoma)",
            "Distinguir fatos de opiniões/sugestões em textos (informativos, jornalísticos, publicitários etc.).",
            "Compreensão em leitura",
            partesDiversificadas = setOf(CULTURA_DE_PAZ)
        ),
        HabilidadeBncc(
            "EF04LP16", LINGUA_PORTUGUESA, "Produção de textos (escrita compartilhada e autônoma)",
            "Produzir notícias sobre fatos ocorridos no universo escolar, digitais ou impressas, para o jornal da escola, noticiando os fatos e seus atores e comentando decorrências, de acordo com as convenções do gênero notícia e considerando a situação comunicativa e o tema/assunto do texto.",
            "Escrita colaborativa", isProducaoTexto = true,
            partesDiversificadas = setOf(INOVACAO_TECNOLOGIA)
        ),
        HabilidadeBncc(
            "EF04LP17", LINGUA_PORTUGUESA, "Oralidade",
            "Produzir jornais radiofônicos ou televisivos e entrevistas veiculadas em rádio, TV e na internet, orientando-se por roteiro ou texto e demonstrando conhecimento dos gêneros jornal falado/televisivo e entrevista.",
            "Planejamento e produção de texto",
            partesDiversificadas = setOf(INOVACAO_TECNOLOGIA)
        ),
        HabilidadeBncc(
            "EF04LP18", LINGUA_PORTUGUESA, "Análise linguística/semiótica (Ortografização)",
            "Analisar o padrão entonacional e a expressão facial e corporal de âncoras de jornais radiofônicos ou televisivos e de entrevistadores/entrevistados.",
            "Forma de composição dos textos",
            partesDiversificadas = setOf(INOVACAO_TECNOLOGIA)
        ),
        HabilidadeBncc(
            "EF04LP19", LINGUA_PORTUGUESA, "Leitura/escuta (compartilhada e autônoma)",
            "Ler e compreender textos expositivos de divulgação científica para crianças, considerando a situação comunicativa e o tema/assunto do texto.",
            "Compreensão em leitura",
            partesDiversificadas = setOf(INOVACAO_TECNOLOGIA, EDUCACAO_AMBIENTAL_PATRIMONIAL)
        ),
        HabilidadeBncc(
            "EF04LP20", LINGUA_PORTUGUESA, "Leitura/escuta (compartilhada e autônoma)",
            "Reconhecer a função de gráficos, diagramas e tabelas em textos, como forma de apresentação de dados e informações.",
            "Imagens analíticas em textos",
            partesDiversificadas = setOf(INOVACAO_TECNOLOGIA)
        ),
        HabilidadeBncc(
            "EF04LP21", LINGUA_PORTUGUESA, "Produção de textos (escrita compartilhada e autônoma)",
            "Planejar e produzir textos sobre temas de interesse, com base em resultados de observações e pesquisas em fontes de informações impressas ou eletrônicas, incluindo, quando pertinente, imagens e gráficos ou tabelas simples, considerando a situação comunicativa e o tema/assunto do texto.",
            "Produção de textos", isProducaoTexto = true,
            partesDiversificadas = setOf(INOVACAO_TECNOLOGIA)
        ),
        HabilidadeBncc(
            "EF04LP22", LINGUA_PORTUGUESA, "Produção de textos (escrita compartilhada e autônoma)",
            "Planejar e produzir, com certa autonomia, verbetes de enciclopédia infantil, digitais ou impressos, considerando a situação comunicativa e o tema/assunto/finalidade do texto.",
            "Escrita autônoma", isProducaoTexto = true,
            partesDiversificadas = setOf(INOVACAO_TECNOLOGIA)
        ),
        HabilidadeBncc(
            "EF04LP23", LINGUA_PORTUGUESA, "Análise linguística/semiótica (Ortografização)",
            "Identificar e reproduzir, em verbetes de enciclopédia infantil, digitais ou impressos, a formatação e diagramação específica desse gênero (título do verbete, definição, detalhamento, curiosidades), considerando a situação comunicativa e o tema/assunto/finalidade do texto.",
            "Forma de composição dos textos / Coesão e articuladores",
            partesDiversificadas = setOf(INOVACAO_TECNOLOGIA)
        ),
        HabilidadeBncc(
            "EF04LP24", LINGUA_PORTUGUESA, "Análise linguística/semiótica (Ortografização)",
            "Identificar e reproduzir, em seu formato, tabelas, diagramas e gráficos em relatórios de observação e pesquisa, como forma de apresentação de dados e informações.",
            "Forma de composição dos textos / Adequação do texto às normas de escrita",
            partesDiversificadas = setOf(INOVACAO_TECNOLOGIA)
        ),
        HabilidadeBncc(
            "EF04LP25", LINGUA_PORTUGUESA, "Produção de textos (escrita compartilhada e autônoma)",
            "Representar cenas de textos dramáticos, reproduzindo as falas das personagens, de acordo com as rubricas de interpretação e movimento indicadas pelo autor.",
            "Escrita autônoma", isProducaoTexto = true
        ),
        HabilidadeBncc(
            "EF04LP26", LINGUA_PORTUGUESA, "Análise linguística/semiótica (Ortografização)",
            "Observar, em poemas concretos, o formato, a distribuição e a diagramação das letras do texto na página.",
            "Forma de composição de textos poéticos visuais"
        ),
        HabilidadeBncc(
            "EF04LP27", LINGUA_PORTUGUESA, "Análise linguística/semiótica (Ortografização)",
            "Identificar, em textos dramáticos, marcadores das falas das personagens e de cena.",
            "Forma de composição de textos dramáticos"
        ),

        // 5º ano específicas
        HabilidadeBncc(
            "EF05LP01", LINGUA_PORTUGUESA, "Análise linguística/semiótica (Ortografização)",
            "Grafar palavras utilizando regras de correspondência fonema-grafema regulares, contextuais e morfológicas e palavras de uso frequente com correspondências irregulares.",
            "Construção do sistema alfabético e da ortografia"
        ),
        HabilidadeBncc(
            "EF05LP02", LINGUA_PORTUGUESA, "Análise linguística/semiótica (Ortografização)",
            "Identificar o caráter polissêmico das palavras (uma mesma palavra com diferentes significados, de acordo com o contexto de uso), comparando o significado de determinados termos utilizados nas áreas científicas com esses mesmos termos utilizados na linguagem usual.",
            "Conhecimento do alfabeto do português do Brasil / Ordem alfabética / Polissemia"
        ),
        HabilidadeBncc(
            "EF05LP03", LINGUA_PORTUGUESA, "Análise linguística/semiótica (Ortografização)",
            "Acentuar corretamente palavras oxítonas, paroxítonas e proparoxítonas.",
            "Conhecimento das diversas grafias do alfabeto / Acentuação"
        ),
        HabilidadeBncc(
            "EF05LP04", LINGUA_PORTUGUESA, "Análise linguística/semiótica (Ortografização)",
            "Diferenciar, na leitura de textos, vírgula, ponto e vírgula, dois-pontos e reconhecer, na leitura de textos, o efeito de sentido que decorre do uso de reticências, aspas, parênteses.",
            "Pontuação"
        ),
        HabilidadeBncc(
            "EF05LP05", LINGUA_PORTUGUESA, "Análise linguística/semiótica (Ortografização)",
            "Identificar a expressão de presente, passado e futuro em tempos verbais do modo indicativo.",
            "Morfologia"
        ),
        HabilidadeBncc(
            "EF05LP06", LINGUA_PORTUGUESA, "Análise linguística/semiótica (Ortografização)",
            "Flexionar, adequadamente, na escrita e na oralidade, os verbos em concordância com pronomes pessoais/nomes sujeitos da oração.",
            "Morfologia"
        ),
        HabilidadeBncc(
            "EF05LP07", LINGUA_PORTUGUESA, "Análise linguística/semiótica (Ortografização)",
            "Identificar, em textos, o uso de conjunções e a relação que estabelecem entre partes do texto: adição, oposição, tempo, causa, condição, finalidade.",
            "Morfologia"
        ),
        HabilidadeBncc(
            "EF05LP08", LINGUA_PORTUGUESA, "Análise linguística/semiótica (Ortografização)",
            "Diferenciar palavras primitivas, derivadas e compostas, e derivadas por adição de prefixo e de sufixo.",
            "Morfologia"
        ),
        HabilidadeBncc(
            "EF05LP09", LINGUA_PORTUGUESA, "Leitura/escuta (compartilhada e autônoma)",
            "Ler e compreender, com autonomia, textos instrucionais de regras de jogo, dentre outros gêneros do campo da vida cotidiana, de acordo com as convenções do gênero e considerando a situação comunicativa e a finalidade do texto.",
            "Compreensão em leitura"
        ),
        HabilidadeBncc(
            "EF05LP10", LINGUA_PORTUGUESA, "Leitura/escuta (compartilhada e autônoma)",
            "Ler e compreender, com autonomia, anedotas, piadas e cartuns, dentre outros gêneros do campo da vida cotidiana, de acordo com as convenções do gênero e considerando a situação comunicativa e a finalidade do texto.",
            "Compreensão em leitura"
        ),
        HabilidadeBncc(
            "EF05LP11", LINGUA_PORTUGUESA, "Produção de textos (escrita compartilhada e autônoma)",
            "Registrar, com autonomia, anedotas, piadas e cartuns, dentre outros gêneros do campo da vida cotidiana, de acordo com as convenções do gênero e considerando a situação comunicativa e a finalidade do texto.",
            "Escrita colaborativa", isProducaoTexto = true
        ),
        HabilidadeBncc(
            "EF05LP12", LINGUA_PORTUGUESA, "Escrita (compartilhada e autônoma)",
            "Planejar e produzir, com autonomia, textos instrucionais de regras de jogo, dentre outros gêneros do campo da vida cotidiana, de acordo com as convenções do gênero e considerando a situação comunicativa e a finalidade do texto.",
            "Escrita colaborativa", isProducaoTexto = true,
            partesDiversificadas = setOf(CULTURA_DE_PAZ)
        ),
        HabilidadeBncc(
            "EF05LP13", LINGUA_PORTUGUESA, "Oralidade",
            "Assistir, em vídeo digital, a postagem de vlog infantil de críticas de brinquedos e livros de literatura infantil e, a partir dele, planejar e produzir resenhas digitais em áudio ou vídeo.",
            "Produção de texto oral",
            partesDiversificadas = setOf(INOVACAO_TECNOLOGIA)
        ),
        HabilidadeBncc(
            "EF05LP14", LINGUA_PORTUGUESA, "Análise linguística/semiótica (Ortografização)",
            "Identificar e reproduzir, em textos de resenha crítica de brinquedos ou livros de literatura infantil, a formatação própria desses textos (apresentação e avaliação do produto).",
            "Forma de composição do texto"
        ),
        HabilidadeBncc(
            "EF05LP15", LINGUA_PORTUGUESA, "Leitura/escuta (compartilhada e autônoma)",
            "Ler/assistir e compreender, com autonomia, notícias, reportagens, vídeos em vlogs argumentativos, dentre outros gêneros do campo político-cidadão, de acordo com as convenções dos gêneros e considerando a situação comunicativa e o tema/assunto do texto.",
            "Compreensão em leitura",
            partesDiversificadas = setOf(INOVACAO_TECNOLOGIA, CULTURA_DE_PAZ)
        ),
        HabilidadeBncc(
            "EF05LP16", LINGUA_PORTUGUESA, "Leitura/escuta (compartilhada e autônoma)",
            "Comparar informações sobre um mesmo fato veiculadas em diferentes mídias e concluir sobre qual é mais confiável e por quê.",
            "Compreensão em leitura",
            partesDiversificadas = setOf(INOVACAO_TECNOLOGIA, CULTURA_DE_PAZ)
        ),
        HabilidadeBncc(
            "EF05LP17", LINGUA_PORTUGUESA, "Produção de textos (escrita compartilhada e autônoma)",
            "Produzir roteiro para edição de uma reportagem digital sobre temas de interesse da turma, a partir de buscas de informações, imagens, áudios e vídeos na internet, de acordo com as convenções do gênero e considerando a situação comunicativa e o tema/assunto do texto.",
            "Escrita colaborativa", isProducaoTexto = true,
            partesDiversificadas = setOf(INOVACAO_TECNOLOGIA)
        ),
        HabilidadeBncc(
            "EF05LP18", LINGUA_PORTUGUESA, "Oralidade",
            "Roteirizar, produzir e editar vídeo para vlogs argumentativos sobre produtos de mídia para público infantil (filmes, desenhos animados, HQs, games etc.), com base em conhecimentos sobre os mesmos, de acordo com as convenções do gênero e considerando a situação comunicativa e o tema/assunto/finalidade do texto.",
            "Planejamento e produção de texto",
            partesDiversificadas = setOf(INOVACAO_TECNOLOGIA)
        ),
        HabilidadeBncc(
            "EF05LP19", LINGUA_PORTUGUESA, "Oralidade",
            "Argumentar oralmente sobre acontecimentos de interesse social, com base em conhecimentos sobre fatos divulgados em TV, rádio, mídia impressa e digital, respeitando pontos de vista diferentes.",
            "Produção de texto",
            partesDiversificadas = setOf(CULTURA_DE_PAZ, INOVACAO_TECNOLOGIA)
        ),
        HabilidadeBncc(
            "EF05LP20", LINGUA_PORTUGUESA, "Análise linguística/semiótica (Ortografização)",
            "Analisar a validade e força de argumentos em argumentações sobre produtos de mídia para público infantil (filmes, desenhos animados, HQs, games etc.), com base em conhecimentos sobre os mesmos.",
            "Forma de composição dos textos",
            partesDiversificadas = setOf(INOVACAO_TECNOLOGIA)
        ),
        HabilidadeBncc(
            "EF05LP21", LINGUA_PORTUGUESA, "Análise linguística/semiótica (Ortografização)",
            "Analisar o padrão entonacional, a expressão facial e corporal e as escolhas de variedade e registro linguísticos de vloggers de vlogs opinativos ou argumentativos.",
            "Forma de composição dos textos",
            partesDiversificadas = setOf(INOVACAO_TECNOLOGIA, CULTURA_AFRO_INDIGENA_REGIONAL)
        ),
        HabilidadeBncc(
            "EF05LP22", LINGUA_PORTUGUESA, "Leitura/escuta (compartilhada e autônoma)",
            "Ler e compreender verbetes de dicionário, identificando a estrutura, as informações gramaticais (significado de abreviaturas) e as informações semânticas.",
            "Compreensão em leitura"
        ),
        HabilidadeBncc(
            "EF05LP23", LINGUA_PORTUGUESA, "Leitura/escuta (compartilhada e autônoma)",
            "Comparar informações apresentadas em gráficos ou tabelas.",
            "Imagens analíticas em textos"
        ),
        HabilidadeBncc(
            "EF05LP24", LINGUA_PORTUGUESA, "Produção de textos (escrita compartilhada e autônoma)",
            "Planejar e produzir texto sobre tema de interesse, organizando resultados de pesquisa em fontes de informação impressas ou digitais, incluindo imagens e gráficos ou tabelas, considerando a situação comunicativa e o tema/assunto do texto.",
            "Produção de textos", isProducaoTexto = true,
            partesDiversificadas = setOf(INOVACAO_TECNOLOGIA)
        ),
        HabilidadeBncc(
            "EF05LP25", LINGUA_PORTUGUESA, "Oralidade",
            "Planejar e produzir, com certa autonomia, verbetes de dicionário, digitais ou impressos, considerando a situação comunicativa e o tema/assunto/finalidade do texto.",
            "Performances orais",
            partesDiversificadas = setOf(INOVACAO_TECNOLOGIA)
        ),
        HabilidadeBncc(
            "EF05LP26", LINGUA_PORTUGUESA, "Análise linguística/semiótica (Ortografização)",
            "Utilizar, ao produzir o texto, conhecimentos linguísticos e gramaticais: regras sintáticas de concordância nominal e verbal, convenções de escrita de citações, pontuação (ponto final, dois-pontos, vírgulas em enumerações) e regras ortográficas.",
            "Forma de composição dos textos / Adequação do texto às normas de escrita"
        ),
        HabilidadeBncc(
            "EF05LP27", LINGUA_PORTUGUESA, "Análise linguística/semiótica (Ortografização)",
            "Utilizar, ao produzir o texto, recursos de coesão pronominal (pronomes anafóricos) e articuladores de relações de sentido (tempo, causa, oposição, conclusão, comparação), com nível adequado de informatividade.",
            "Forma de composição dos textos / Coesão e articuladores"
        ),
        HabilidadeBncc(
            "EF05LP28", LINGUA_PORTUGUESA, "Análise linguística/semiótica (Ortografização)",
            "Observar, em ciberpoemas e minicontos infantis em mídia digital, os recursos multissemióticos presentes nesses textos digitais.",
            "Forma de composição de textos poéticos visuais",
            partesDiversificadas = setOf(INOVACAO_TECNOLOGIA)
        ),

        // 1º e 2º ano compartilhadas (EF12LP)
        HabilidadeBncc(
            "EF12LP01", LINGUA_PORTUGUESA, "Leitura/escuta (compartilhada e autônoma)",
            "Ler palavras novas com precisão na decodificação, no caso de palavras de uso frequente, ler globalmente, por memorização.",
            "Decodificação / Fluência de leitura"
        ),
        HabilidadeBncc(
            "EF12LP02", LINGUA_PORTUGUESA, "Leitura/escuta (compartilhada e autônoma)",
            "Buscar, selecionar e ler, com a mediação do professor (leitura compartilhada), textos que circulam em meios impressos ou digitais, de acordo com as necessidades e interesses.",
            "Formação de leitor",
            partesDiversificadas = setOf(INOVACAO_TECNOLOGIA)
        ),
        HabilidadeBncc(
            "EF12LP03", LINGUA_PORTUGUESA, "Escrita (compartilhada e autônoma)",
            "Copiar textos breves, mantendo suas características e voltando para o texto sempre que tiver dúvidas sobre sua distribuição gráfica, espaçamento entre as palavras, escrita das palavras e pontuação.",
            "Construção do sistema alfabético / Estabelecimento de relações anafóricas na referenciação e construção da coesão", isProducaoTexto = true
        ),
        HabilidadeBncc(
            "EF12LP04", LINGUA_PORTUGUESA, "Leitura/escuta (compartilhada e autônoma)",
            "Ler e compreender, em colaboração com os colegas e com a ajuda do professor ou já com certa autonomia, listas, agendas, calendários, avisos, convites, receitas, instruções de montagem (digitais ou impressos), dentre outros gêneros do campo da vida cotidiana, considerando a situação comunicativa e o tema/assunto do texto e relacionando sua forma de organização à sua finalidade.",
            "Compreensão em leitura",
            partesDiversificadas = setOf(INOVACAO_TECNOLOGIA)
        ),
        HabilidadeBncc(
            "EF12LP05", LINGUA_PORTUGUESA, "Escrita (compartilhada e autônoma)",
            "Planejar e produzir, em colaboração com os colegas e com a ajuda do professor, (re)contagens de histórias, poemas e outros textos versificados (letras de canção, quadrinhas, cordel), poemas visuais, tiras e histórias em quadrinhos, dentre outros gêneros do campo artístico-literário, considerando a situação comunicativa e a finalidade do texto.",
            "Escrita compartilhada", isProducaoTexto = true,
            partesDiversificadas = setOf(CULTURA_AFRO_INDIGENA_REGIONAL)
        ),
        HabilidadeBncc(
            "EF12LP06", LINGUA_PORTUGUESA, "Oralidade",
            "Planejar e produzir, em colaboração com os colegas e com a ajuda do professor, recados, avisos, convites, receitas, instruções de montagem, dentre outros gêneros do campo da vida cotidiana, que possam ser repassados oralmente por meio de ferramentas digitais, em áudio ou vídeo, considerando a situação comunicativa e o tema/assunto/finalidade do texto.",
            "Produção de texto oral",
            partesDiversificadas = setOf(INOVACAO_TECNOLOGIA)
        ),
        HabilidadeBncc(
            "EF12LP07", LINGUA_PORTUGUESA, "Análise linguística/semiótica (Alfabetização)",
            "Identificar e (re)produzir, em cantiga, quadras, quadrinhas, parlendas, trava-línguas e canções, rimas, aliterações, assonâncias, o ritmo de fala relacionado ao ritmo e à melodia das músicas e seus efeitos de sentido.",
            "Forma de composição do texto",
            partesDiversificadas = setOf(CULTURA_AFRO_INDIGENA_REGIONAL)
        ),
        HabilidadeBncc(
            "EF12LP08", LINGUA_PORTUGUESA, "Leitura/escuta (compartilhada e autônoma)",
            "Ler e compreender, em colaboração com os colegas e com a ajuda do professor, fotolegendas em notícias, manchetes e lides em notícias, álbum de fotos digital noticioso e notícias curtas para público infantil, dentre outros gêneros do campo jornalístico, considerando a situação comunicativa e o tema/assunto do texto.",
            "Compreensão em leitura",
            partesDiversificadas = setOf(INOVACAO_TECNOLOGIA)
        ),
        HabilidadeBncc(
            "EF12LP09", LINGUA_PORTUGUESA, "Leitura/escuta (compartilhada e autônoma)",
            "Ler e compreender, em colaboração com os colegas e com a ajuda do professor, slogans, anúncios publicitários e textos de campanhas de conscientização destinados ao público infantil, dentre outros gêneros do campo publicitário, considerando a situação comunicativa e o tema/assunto do texto.",
            "Compreensão em leitura",
            partesDiversificadas = setOf(CULTURA_DE_PAZ, EDUCACAO_AMBIENTAL_PATRIMONIAL)
        ),
        HabilidadeBncc(
            "EF12LP10", LINGUA_PORTUGUESA, "Leitura/escuta (compartilhada e autônoma)",
            "Ler e compreender, em colaboração com os colegas e com a ajuda do professor, cartazes, avisos, folhetos, regras e regulamentos que organizam a vida na comunidade escolar, dentre outros gêneros do campo da atuação cidadã, considerando a situação comunicativa e o tema/assunto do texto.",
            "Compreensão em leitura",
            partesDiversificadas = setOf(CULTURA_DE_PAZ)
        ),
        HabilidadeBncc(
            "EF12LP11", LINGUA_PORTUGUESA, "Escrita (compartilhada e autônoma)",
            "Escrever, em colaboração com os colegas e com a ajuda do professor, fotolegendas em notícias, manchetes e lides em notícias, álbum de fotos digital noticioso e notícias curtas para público infantil, digitais ou impressos, dentre outros gêneros do campo jornalístico, considerando a situação comunicativa e o tema/assunto do texto.",
            "Escrita compartilhada", isProducaoTexto = true,
            partesDiversificadas = setOf(INOVACAO_TECNOLOGIA)
        ),
        HabilidadeBncc(
            "EF12LP12", LINGUA_PORTUGUESA, "Escrita (compartilhada e autônoma)",
            "Escrever, em colaboração com os colegas e com a ajuda do professor, slogans, anúncios publicitários e textos de campanhas de conscientização destinados ao público infantil, dentre outros gêneros do campo publicitário, considerando a situação comunicativa e o tema/assunto/finalidade do texto.",
            "Escrita", isProducaoTexto = true,
            partesDiversificadas = setOf(CULTURA_DE_PAZ, EDUCACAO_AMBIENTAL_PATRIMONIAL)
        ),
        HabilidadeBncc(
            "EF12LP13", LINGUA_PORTUGUESA, "Oralidade",
            "Planejar, em colaboração com os colegas e com a ajuda do professor, slogans e peça de campanha de conscientização destinada ao público infantil que possam ser repassados oralmente por meio de ferramentas digitais, em áudio ou vídeo, considerando a situação comunicativa e o tema/assunto/finalidade do texto.",
            "Produção de texto oral",
            partesDiversificadas = setOf(INOVACAO_TECNOLOGIA, CULTURA_DE_PAZ, EDUCACAO_AMBIENTAL_PATRIMONIAL)
        ),
        HabilidadeBncc(
            "EF12LP14", LINGUA_PORTUGUESA, "Análise linguística/semiótica (Alfabetização)",
            "Identificar e reproduzir, em fotolegendas de notícias, álbum de fotos digital noticioso, cartas de leitor (revista infantil), digitais ou impressos, a formatação e diagramação específica de cada um desses gêneros, inclusive em suas versões orais.",
            "Forma de composição do texto",
            partesDiversificadas = setOf(INOVACAO_TECNOLOGIA)
        ),
        HabilidadeBncc(
            "EF12LP15", LINGUA_PORTUGUESA, "Análise linguística/semiótica (Alfabetização)",
            "Identificar a forma de composição de slogans publicitários.",
            "Forma de composição do texto"
        ),
        HabilidadeBncc(
            "EF12LP16", LINGUA_PORTUGUESA, "Análise linguística/semiótica (Alfabetização)",
            "Identificar e reproduzir, em anúncios publicitários e textos de campanhas de conscientização destinados ao público infantil (orais e escritos, digitais ou impressos), a formatação e diagramação específica de cada um desses gêneros, inclusive o uso de imagens.",
            "Forma de composição do texto",
            partesDiversificadas = setOf(CULTURA_DE_PAZ, EDUCACAO_AMBIENTAL_PATRIMONIAL, INOVACAO_TECNOLOGIA)
        ),
        HabilidadeBncc(
            "EF12LP17", LINGUA_PORTUGUESA, "Leitura/escuta (compartilhada e autônoma)",
            "Ler e compreender, em colaboração com os colegas e com a ajuda do professor, enunciados de tarefas escolares, diagramas, curiosidades, pequenos relatos de experimentos, entrevistas, verbetes de enciclopédia infantil, entre outros gêneros do campo investigativo, considerando a situação comunicativa e o tema/assunto do texto.",
            "Compreensão em leitura"
        ),
        HabilidadeBncc(
            "EF12LP18", LINGUA_PORTUGUESA, "Leitura/escuta (compartilhada e autônoma)",
            "Apreciar poemas e outros textos versificados, observando rimas, sonoridades, jogos de palavras, reconhecendo seu pertencimento ao mundo imaginário e sua dimensão de encantamento, jogo e fruição.",
            "Apreciação estética / Estilo"
        ),
        HabilidadeBncc(
            "EF12LP19", LINGUA_PORTUGUESA, "Análise linguística/semiótica (Alfabetização)",
            "Reconhecer, em textos versificados, rimas, sonoridades, jogos de palavras, palavras, expressões, comparações, relacionando-as com sensações e associações.",
            "Formas de composição de textos poéticos"
        ),

        // 1º ao 5º ano compartilhadas (EF15LP)
        HabilidadeBncc(
            "EF15LP01", LINGUA_PORTUGUESA, "Leitura/escuta (compartilhada e autônoma)",
            "Identificar a função social de textos que circulam em campos da vida social dos quais participa cotidianamente (a casa, a rua, a comunidade, a escola) e nas mídias impressa, de massa e digital, reconhecendo para que foram produzidos, onde circulam, quem os produziu e a quem se destinam.",
            "Reconstrução das condições de produção e recepção de textos",
            partesDiversificadas = setOf(INOVACAO_TECNOLOGIA, CULTURA_DE_PAZ)
        ),
        HabilidadeBncc(
            "EF15LP02", LINGUA_PORTUGUESA, "Leitura/escuta (compartilhada e autônoma)",
            "Estabelecer expectativas em relação ao texto que vai ler (pressuposições antecipadoras dos sentidos, da forma e da função social do texto), apoiando-se em seus conhecimentos prévios sobre as condições de produção e recepção desse texto, o gênero, o suporte e o universo temático, bem como sobre saliências textuais, recursos gráficos, imagens, dados da própria obra (índice, prefácio etc.), confirmando antecipações e inferências realizadas antes e durante a leitura de textos, checando a adequação das hipóteses realizadas.",
            "Estratégia de leitura"
        ),
        HabilidadeBncc(
            "EF15LP03", LINGUA_PORTUGUESA, "Leitura/escuta (compartilhada e autônoma)",
            "Localizar informações explícitas em textos.",
            "Estratégia de leitura"
        ),
        HabilidadeBncc(
            "EF15LP04", LINGUA_PORTUGUESA, "Leitura/escuta (compartilhada e autônoma)",
            "Identificar o efeito de sentido produzido pelo uso de recursos expressivos gráfico-visuais em textos multissemióticos.",
            "Estratégia de leitura",
            partesDiversificadas = setOf(INOVACAO_TECNOLOGIA)
        ),
        HabilidadeBncc(
            "EF15LP05", LINGUA_PORTUGUESA, "Produção de textos (escrita compartilhada e autônoma)",
            "Planejar, com a ajuda do professor, o texto que será produzido, considerando a situação comunicativa, os interlocutores (quem escreve/para quem escreve); a finalidade ou o propósito (escrever para quê); a circulação (onde o texto vai circular); o suporte (qual é o portador do texto); a linguagem, organização e forma do texto e seu tema, pesquisando em meios impressos ou digitais, sempre que for preciso, informações necessárias à produção do texto, organizando em tópicos os dados e as fontes pesquisadas.",
            "Planejamento de texto", isProducaoTexto = true,
            partesDiversificadas = setOf(INOVACAO_TECNOLOGIA)
        ),
        HabilidadeBncc(
            "EF15LP06", LINGUA_PORTUGUESA, "Produção de textos (escrita compartilhada e autônoma)",
            "Reler e revisar o texto produzido com a ajuda do professor e a colaboração dos colegas, para corrigi-lo e aprimorá-lo, fazendo cortes, acréscimos, reformulações, correções de ortografia e pontuação.",
            "Revisão de textos", isProducaoTexto = true
        ),
        HabilidadeBncc(
            "EF15LP07", LINGUA_PORTUGUESA, "Produção de textos (escrita compartilhada e autônoma)",
            "Editar a versão final do texto, em colaboração com os colegas e com a ajuda do professor, ilustrando, quando for o caso, em suporte adequado, manual ou digital.",
            "Edição de textos", isProducaoTexto = true,
            partesDiversificadas = setOf(INOVACAO_TECNOLOGIA)
        ),
        HabilidadeBncc(
            "EF15LP08", LINGUA_PORTUGUESA, "Produção de textos (escrita compartilhada e autônoma)",
            "Utilizar software, inclusive programas de edição de texto, para editar e publicar os textos produzidos, explorando os recursos multissemióticos disponíveis.",
            "Utilização de tecnologia digital", isProducaoTexto = true,
            partesDiversificadas = setOf(INOVACAO_TECNOLOGIA)
        ),
        HabilidadeBncc(
            "EF15LP09", LINGUA_PORTUGUESA, "Oralidade",
            "Expressar-se em situações de intercâmbio oral com clareza, preocupando-se em ser compreendido pelo interlocutor e usando a palavra com tom de voz audível, boa articulação e ritmo adequado.",
            "Oralidade pública / Intercâmbio conversacional em sala de aula",
            partesDiversificadas = setOf(CULTURA_DE_PAZ)
        ),
        HabilidadeBncc(
            "EF15LP10", LINGUA_PORTUGUESA, "Oralidade",
            "Escutar, com atenção, falas de professores e colegas, formulando perguntas pertinentes ao tema e solicitando esclarecimentos sempre que necessário.",
            "Escuta atenta",
            partesDiversificadas = setOf(CULTURA_DE_PAZ)
        ),
        HabilidadeBncc(
            "EF15LP11", LINGUA_PORTUGUESA, "Oralidade",
            "Reconhecer características da conversação espontânea presencial, respeitando os turnos de fala, selecionando e utilizando, durante a conversação, formas de tratamento adequadas, de acordo com a situação e a posição do interlocutor.",
            "Características da conversação espontânea",
            partesDiversificadas = setOf(CULTURA_DE_PAZ)
        ),
        HabilidadeBncc(
            "EF15LP12", LINGUA_PORTUGUESA, "Oralidade",
            "Atribuir significado a aspectos não linguísticos (paralinguísticos) observados na fala, como direção do olhar, riso, gestos, movimentos da cabeça (de concordância ou discordância), expressão corporal, tom de voz.",
            "Aspectos não linguísticos (paralinguísticos) no ato da fala",
            partesDiversificadas = setOf(CULTURA_DE_PAZ)
        ),
        HabilidadeBncc(
            "EF15LP13", LINGUA_PORTUGUESA, "Oralidade",
            "Identificar finalidades da interação oral em diferentes contextos comunicativos (solicitar informações, apresentar opiniões, informar, relatar experiências etc.).",
            "Relato oral / Registro formal e informal",
            partesDiversificadas = setOf(CULTURA_DE_PAZ)
        ),
        HabilidadeBncc(
            "EF15LP14", LINGUA_PORTUGUESA, "Leitura/escuta (compartilhada e autônoma)",
            "Construir o sentido de histórias em quadrinhos e tirinhas, relacionando imagens e palavras e interpretando recursos gráficos (tipos de balões, de letras, onomatopeias).",
            "Leitura de imagens em narrativas visuais"
        ),
        HabilidadeBncc(
            "EF15LP15", LINGUA_PORTUGUESA, "Leitura/escuta (compartilhada e autônoma)",
            "Reconhecer que os textos literários fazem parte do mundo do imaginário e apresentam uma dimensão lúdica, de encantamento, valorizando-os, em sua diversidade cultural, como patrimônio artístico da humanidade.",
            "Formação do leitor literário",
            partesDiversificadas = setOf(CULTURA_AFRO_INDIGENA_REGIONAL, EDUCACAO_AMBIENTAL_PATRIMONIAL)
        ),
        HabilidadeBncc(
            "EF15LP16", LINGUA_PORTUGUESA, "Leitura/escuta (compartilhada e autônoma)",
            "Ler e compreender, em colaboração com os colegas e com a ajuda do professor e, mais tarde, de maneira autônoma, textos narrativos de maior porte como contos (populares, de fadas, acumulativos, de assombração etc.) e crônicas.",
            "Leitura colaborativa e autônoma",
            partesDiversificadas = setOf(CULTURA_AFRO_INDIGENA_REGIONAL)
        ),
        HabilidadeBncc(
            "EF15LP17", LINGUA_PORTUGUESA, "Leitura/escuta (compartilhada e autônoma)",
            "Apreciar poemas visuais e concretos, observando efeitos de sentido criados pelo formato do texto na página, distribuição e diagramação das letras, pelas ilustrações e por outros efeitos visuais.",
            "Apreciação estética / Estilo"
        ),
        HabilidadeBncc(
            "EF15LP18", LINGUA_PORTUGUESA, "Leitura/escuta (compartilhada e autônoma)",
            "Relacionar texto com ilustrações e outros recursos gráficos.",
            "Formação do leitor literário / Leitura multissemiótica"
        ),
        HabilidadeBncc(
            "EF15LP19", LINGUA_PORTUGUESA, "Oralidade",
            "Recontar oralmente, com e sem apoio de imagem, textos literários lidos pelo professor.",
            "Contagem de histórias"
        ),

        // 3º ao 5º ano compartilhadas (EF35LP)
        HabilidadeBncc(
            "EF35LP01", LINGUA_PORTUGUESA, "Leitura/escuta (compartilhada e autônoma)",
            "Ler e compreender, silenciosamente e, em seguida, em voz alta, com autonomia e fluência, textos curtos com nível de textualidade adequado.",
            "Decodificação / Fluência de leitura"
        ),
        HabilidadeBncc(
            "EF35LP02", LINGUA_PORTUGUESA, "Leitura/escuta (compartilhada e autônoma)",
            "Selecionar livros da biblioteca e/ou do cantinho de leitura da sala de aula e/ou disponíveis em meios digitais para leitura individual, justificando a escolha e compartilhando com os colegas sua opinião, após a leitura.",
            "Formação de leitor",
            partesDiversificadas = setOf(INOVACAO_TECNOLOGIA)
        ),
        HabilidadeBncc(
            "EF35LP03", LINGUA_PORTUGUESA, "Leitura/escuta (compartilhada e autônoma)",
            "Identificar a ideia central do texto, demonstrando compreensão global.",
            "Compreensão"
        ),
        HabilidadeBncc(
            "EF35LP04", LINGUA_PORTUGUESA, "Leitura/escuta (compartilhada e autônoma)",
            "Inferir informações implícitas nos textos lidos.",
            "Estratégia de leitura"
        ),
        HabilidadeBncc(
            "EF35LP05", LINGUA_PORTUGUESA, "Leitura/escuta (compartilhada e autônoma)",
            "Inferir o sentido de palavras ou expressões desconhecidas em textos, com base no contexto da frase ou do texto.",
            "Estratégia de leitura"
        ),
        HabilidadeBncc(
            "EF35LP06", LINGUA_PORTUGUESA, "Leitura/escuta (compartilhada e autônoma)",
            "Recuperar relações entre partes de um texto, identificando substituições lexicais (de substantivos por sinônimos) ou pronominais (uso de pronomes anafóricos – pessoais, possessivos, demonstrativos) que contribuem para a continuidade do texto.",
            "Estratégia de leitura"
        ),
        HabilidadeBncc(
            "EF35LP07", LINGUA_PORTUGUESA, "Produção de textos (escrita compartilhada e autônoma)",
            "Utilizar, ao produzir um texto, conhecimentos linguísticos e gramaticais, tais como ortografia, regras básicas de concordância nominal e verbal, pontuação (ponto final, ponto de exclamação, ponto de interrogação, vírgulas em enumerações) e pontuação do discurso direto, quando for o caso.",
            "Construção do sistema alfabético / Convenções da escrita", isProducaoTexto = true
        ),
        HabilidadeBncc(
            "EF35LP08", LINGUA_PORTUGUESA, "Produção de textos (escrita compartilhada e autônoma)",
            "Utilizar, ao produzir um texto, recursos de referenciação (por substituição lexical ou por pronomes pessoais, possessivos e demonstrativos), vocabulário apropriado ao gênero, recursos de coesão pronominal (pronomes anafóricos) e articuladores de relações de sentido (tempo, causa, oposição, conclusão, comparação), com nível suficiente de informatividade.",
            "Construção do sistema alfabético / Estabelecimento de relações anafóricas na referenciação e construção da coesão", isProducaoTexto = true
        ),
        HabilidadeBncc(
            "EF35LP09", LINGUA_PORTUGUESA, "Produção de textos (escrita compartilhada e autônoma)",
            "Organizar o texto em unidades de sentido, dividindo-o em parágrafos segundo as normas gráficas e de acordo com as características do gênero textual.",
            "Planejamento de texto / Progressão temática e paragrafação", isProducaoTexto = true
        ),
        HabilidadeBncc(
            "EF35LP10", LINGUA_PORTUGUESA, "Oralidade",
            "Identificar gêneros do discurso oral, utilizados em diferentes situações e contextos comunicativos, e suas características linguístico-expressivas e composicionais (conversação espontânea, conversação telefônica, entrevistas pessoais, entrevistas no rádio ou na TV, debate, noticiário de rádio e TV, narração de jogos esportivos no rádio e TV, aula, debate etc.).",
            "Forma de composição de gêneros orais",
            partesDiversificadas = setOf(INOVACAO_TECNOLOGIA)
        ),
        HabilidadeBncc(
            "EF35LP11", LINGUA_PORTUGUESA, "Oralidade",
            "Ouvir gravações, canções, textos falados em diferentes variedades linguísticas, identificando características regionais, urbanas e rurais da fala e respeitando as diversas variedades linguísticas como características do uso da língua por diferentes grupos regionais ou diferentes culturas locais, rejeitando preconceitos linguísticos.",
            "Variação linguística",
            partesDiversificadas = setOf(CULTURA_AFRO_INDIGENA_REGIONAL, CULTURA_DE_PAZ)
        ),
        HabilidadeBncc(
            "EF35LP12", LINGUA_PORTUGUESA, "Análise linguística/semiótica (Ortografização)",
            "Recorrer ao dicionário para esclarecer dúvida sobre a escrita de palavras, especialmente no caso de palavras com relações irregulares fonema-grafema.",
            "Construção do sistema alfabético e da ortografia"
        ),
        HabilidadeBncc(
            "EF35LP13", LINGUA_PORTUGUESA, "Análise linguística/semiótica (Ortografização)",
            "Memorizar a grafia de palavras de uso frequente nas quais as relações fonema-grafema são irregulares e com h inicial que não representa fonema.",
            "Construção do sistema alfabético e da ortografia"
        ),
        HabilidadeBncc(
            "EF35LP14", LINGUA_PORTUGUESA, "Análise linguística/semiótica (Ortografização)",
            "Identificar em textos e usar na produção textual pronomes pessoais, possessivos e demonstrativos, como recurso coesivo anafórico.",
            "Morfologia"
        ),
        HabilidadeBncc(
            "EF35LP15", LINGUA_PORTUGUESA, "Produção de textos (escrita compartilhada e autônoma)",
            "Opinar e defender ponto de vista sobre tema polêmico relacionado a situações vivenciadas na escola e/ou na comunidade, utilizando registro formal e estrutura adequada à argumentação, considerando a situação comunicativa e o tema/assunto do texto.",
            "Escrita colaborativa", isProducaoTexto = true,
            partesDiversificadas = setOf(CULTURA_DE_PAZ)
        ),
        HabilidadeBncc(
            "EF35LP16", LINGUA_PORTUGUESA, "Análise linguística/semiótica (Ortografização)",
            "Identificar e reproduzir, em notícias, manchetes, lides e corpo de notícias simples para público infantil e cartas de reclamação (revista infantil), digitais ou impressos, a formatação e diagramação específica de cada um desses gêneros, inclusive em suas versões orais.",
            "Forma de composição dos textos",
            partesDiversificadas = setOf(INOVACAO_TECNOLOGIA)
        ),
        HabilidadeBncc(
            "EF35LP17", LINGUA_PORTUGUESA, "Leitura/escuta (compartilhada e autônoma)",
            "Buscar e selecionar, com o apoio do professor, informações de interesse sobre fenômenos sociais e naturais, em textos que circulam em meios impressos ou digitais.",
            "Pesquisa",
            partesDiversificadas = setOf(INOVACAO_TECNOLOGIA, EDUCACAO_AMBIENTAL_PATRIMONIAL)
        ),
        HabilidadeBncc(
            "EF35LP18", LINGUA_PORTUGUESA, "Oralidade",
            "Escutar, com atenção, apresentações de trabalhos realizadas por colegas, formulando perguntas pertinentes ao tema e solicitando esclarecimentos sempre que necessário.",
            "Escuta de textos orais",
            partesDiversificadas = setOf(CULTURA_DE_PAZ)
        ),
        HabilidadeBncc(
            "EF35LP19", LINGUA_PORTUGUESA, "Oralidade",
            "Recuperar as ideias principais em situações formais de escuta de exposições, apresentações e palestras.",
            "Compreensão de textos orais"
        ),
        HabilidadeBncc(
            "EF35LP20", LINGUA_PORTUGUESA, "Oralidade",
            "Expor trabalhos ou pesquisas escolares, em sala de aula, com apoio de recursos multissemióticos (imagens, diagrama, tabelas etc.), orientando-se por roteiro escrito, planejando o tempo de fala e adequando a linguagem à situação comunicativa.",
            "Planejamento de texto oral / Exposição oral",
            partesDiversificadas = setOf(INOVACAO_TECNOLOGIA)
        ),
        HabilidadeBncc(
            "EF35LP21", LINGUA_PORTUGUESA, "Leitura/escuta (compartilhada e autônoma)",
            "Ler e compreender, de forma autônoma, textos literários de diferentes gêneros e extensões, inclusive aqueles sem ilustrações, estabelecendo preferências por gêneros, temas, autores.",
            "Formação do leitor literário"
        ),
        HabilidadeBncc(
            "EF35LP22", LINGUA_PORTUGUESA, "Leitura/escuta (compartilhada e autônoma)",
            "Perceber diálogos em textos narrativos, observando o efeito de sentido de verbos de enunciação e, se for o caso, o uso de variedades linguísticas no discurso direto.",
            "Formação do leitor literário / Leitura multissemiótica",
            partesDiversificadas = setOf(CULTURA_AFRO_INDIGENA_REGIONAL)
        ),
        HabilidadeBncc(
            "EF35LP23", LINGUA_PORTUGUESA, "Leitura/escuta (compartilhada e autônoma)",
            "Apreciar poemas e outros textos versificados, observando rimas, aliterações e diferentes modos de divisão dos versos, estrofes e refrões e seu efeito de sentido.",
            "Apreciação estética / Estilo"
        ),
        HabilidadeBncc(
            "EF35LP24", LINGUA_PORTUGUESA, "Leitura/escuta (compartilhada e autônoma)",
            "Identificar funções do texto dramático (escrito para ser encenado) e sua organização por meio de diálogos entre personagens e marcadores das falas das personagens e de cena.",
            "Textos dramáticos"
        ),
        HabilidadeBncc(
            "EF35LP25", LINGUA_PORTUGUESA, "Produção de textos (escrita compartilhada e autônoma)",
            "Criar narrativas ficcionais, com certa autonomia, utilizando detalhes descritivos, sequências de eventos e imagens apropriadas para sustentar o sentido do texto, e marcadores de tempo, espaço e de fala de personagens.",
            "Escrita autônoma e compartilhada", isProducaoTexto = true
        ),
        HabilidadeBncc(
            "EF35LP26", LINGUA_PORTUGUESA, "Produção de textos (escrita compartilhada e autônoma)",
            "Ler e compreender, com certa autonomia, narrativas ficcionais que apresentem cenários e personagens, observando os elementos da estrutura narrativa: enredo, tempo, espaço, personagens, narrador e a construção do discurso indireto e discurso direto.",
            "Escrita autônoma e compartilhada", isProducaoTexto = true
        ),
        HabilidadeBncc(
            "EF35LP27", LINGUA_PORTUGUESA, "Produção de textos (escrita compartilhada e autônoma)",
            "Ler e compreender, com certa autonomia, textos em versos, explorando rimas, sons e jogos de palavras, imagens poéticas (sentidos figurados) e recursos visuais e sonoros.",
            "Escrita autônoma", isProducaoTexto = true
        ),
        HabilidadeBncc(
            "EF35LP28", LINGUA_PORTUGUESA, "Oralidade",
            "Declamar poemas, com entonação, postura e interpretação adequadas.",
            "Declamação"
        ),
        HabilidadeBncc(
            "EF35LP29", LINGUA_PORTUGUESA, "Análise linguística/semiótica (Ortografização)",
            "Identificar, em narrativas, cenário, personagem central, conflito gerador, resolução e o ponto de vista com base no qual histórias são narradas, diferenciando narrativas em primeira e terceira pessoas.",
            "Formas de composição de narrativas"
        ),
        HabilidadeBncc(
            "EF35LP30", LINGUA_PORTUGUESA, "Análise linguística/semiótica (Ortografização)",
            "Diferenciar discurso indireto e discurso direto, determinando o efeito de sentido de verbos de enunciação e explicando o uso de variedades linguísticas no discurso direto, quando for o caso.",
            "Discurso direto e indireto",
            partesDiversificadas = setOf(CULTURA_AFRO_INDIGENA_REGIONAL)
        ),
        HabilidadeBncc(
            "EF35LP31", LINGUA_PORTUGUESA, "Análise linguística/semiótica (Ortografização)",
            "Identificar, em textos versificados, efeitos de sentido decorrentes do uso de recursos rítmicos e sonoros e de metáforas.",
            "Forma de composição de textos poéticos"
        )
    ).associateBy { it.codigo }
}
