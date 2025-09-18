package br.unifesp.gsferreira16.unifespchecklist;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;

/*
21/05 - Visualização com barra de progresso, comparando com a matriz de engenharia de computação (Sinalizar quantos semestres até formação)
21/05 - Verificar requisitos de atividades complementares
04/06 - Identificar UCs obrigatórias faltantes
04/06 - Inserir UCs manualmente, contendo informações como Nome, Carga Horária e Tipo de Horas
04/06 - Apontar quais eixos de carga horária complementar estão no limite
25/06 - Gerar relatório de progresso no curso e UCs faltantes ao aluno
25/06 - Melhorar tela de visualização das horas complementares
25/06 - Arrumar maximização de tela
25/06 - Possibilidade: Função de alterar fonte (Página de configurações)
02/07 - Construção de árvore das UCs do curso
02/07 - Teste de executável
02/07 - Apresentar documentação do projeto
 */
public class HelloApplication extends Application {

    @Override
    public void start(Stage stage) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(HelloApplication.class.getResource("hello-view.fxml"));
        Scene scene = new Scene(fxmlLoader.load());
        stage.setTitle("Progressão de UCs UNIFESP");
        stage.setScene(scene);
        stage.setMaximized(true);
        stage.show();
    }
}