

from abc import ABC, abstractmethod
from typing import List

class FormaGeometrica(ABC):
    """
    Classe base abstrata para formas geométricas.

    Atributos:
       
    """
    def __init__(self, nome: str) -> None:
        self.nome = nome

    @abstractmethod
    def desenhar(self) -> None:
        """Método abstrato para desenhar a forma."""
        pass

class Circulo(FormaGeometrica):
    """
    Representa a forma geométrica 'Círculo'.

    Atributos:
        raio (float): O raio do círculo.
    """
    def __init__(self, raio: float) -> None:
        super().__init__("Círculo")
        if raio <= 0:
            raise ValueError("O raio deve ser um valor positivo.")
        self.raio = raio

    def desenhar(self) -> None:
        print(f"Desenhando um {self.nome} com raio {self.raio}.")

class Retangulo(FormaGeometrica):
    """
    Representa a forma geométrica 'Retângulo'.

    Atributos:
        largura (float): A largura do retângulo.
        altura (float): A altura do retângulo.
    """
    def __init__(self, largura: float, altura: float) -> None:
        super().__init__("Retângulo")
        if largura <= 0 or altura <= 0:
            raise ValueError("Largura and altura devem ser valores positivos.")
        self.largura = largura
        self.altura = altura

    def desenhar(self) -> None:
        print(f"Desenhando um {self.nome} com largura {self.largura} e altura {self.altura}.")

def main() -> None:
    """
    Função principal para demonstrar o polimorfismo com formas geométricas.
    """
    # A tipagem List[FormaGeometrica] garante que a lista conterá apenas objetos
    # que herdam de FormaGeometrica, permitindo o polimorfismo.
    formas: List[FormaGeometrica] = [
        Circulo(raio=5.5),
        Retangulo(largura=10.0, altura=4.2)
    ]

    print("--- Demonstração do Exercício 1 (Refatorado) ---")
    for forma in formas:
        # O método desenhar() é chamado de forma polimórfica.
        forma.desenhar()

if __name__ == "__main__":
    main()

  from abc import ABC, abstractmethod

# Classe Abstrata
class InstrumentoMusical(ABC):
    """
    Classe abstrata base para todos os instrumentos musicais.
    Define o comportamento comum 'tocar()'.
    """
    def __init__(self, nome):
        self.nome = nome

    @abstractmethod
    def tocar(self):
        """
        Método abstrato que deve ser implementado pelas subclasses.
        Simula o som do instrumento.
        """
        pass

# Subclasses Concretas
class Violino(InstrumentoMusical):
    """
    Representa um violino.
    """
    def __init__(self):
        super().__init__("Violino")

    def tocar(self):
        """
        Implementação do método tocar para Violino.
        """
        print(f"{self.nome}: Tlim-tlim-tlim (cordas friccionadas)")

class Flauta(InstrumentoMusical):
    """
    Representa uma flauta.
    """
    def __init__(self):
        super().__init__("Flauta")

    def tocar(self):
        """
        Implementação do método tocar para Flauta.
        """
        print(f"{self.nome}: Fiu-fiu-fiu (soprado)")

class Bateria(InstrumentoMusical):
    """
    Representa uma bateria.
    """
    def __init__(self):
        super().__init__("Bateria")

    def tocar(self):
        """
        Implementação do método tocar para Bateria.
        """
        print(f"{self.nome}: Tum-tá-tum (percussão)")

# Classe Orquestra
class Orquestra:
    """
    Classe que gerencia e apresenta uma coleção de instrumentos musicais.
    """
    def __init__(self):
        self.instrumentos = []

    def adicionar_instrumento(self, instrumento: InstrumentoMusical):
        """
        Adiciona um instrumento à orquestra.
        """
        if isinstance(instrumento, InstrumentoMusical):
            self.instrumentos.append(instrumento)
        else:
            print(f"Erro: {instrumento} não é um InstrumentoMusical válido.")

    def apresentar(self):
        """
        Faz com que todos os instrumentos da orquestra toquem.
        Demonstra o polimorfismo.
        """
        print("\nA Orquestra começa a tocar:")
        for instrumento in self.instrumentos:
            instrumento.tocar()
        print("A Orquestra termina a apresentação.")

# Demonstração de Polimorfismo
if __name__ == "__main__":
    # Criação da orquestra e dos instrumentos
    minha_orquestra = Orquestra()
    violino1 = Violino()
    flauta1 = Flauta()
    bateria1 = Bateria()

    # Adicionando instrumentos à orquestra
    minha_orquestra.adicionar_instrumento(violino1)
    minha_orquestra.adicionar_instrumento(flauta1)
    minha_orquestra.adicionar_instrumento(bateria1)
    minha_orquestra.adicionar_instrumento(Violino()) # Adicionando outro violino

    print("--- Demonstração do Exercício 2: Instrumentos Musicais ---")
    # Apresentação da orquestra
    minha_orquestra.apresentar()

  from abc import ABC, abstractmethod

# Classe Abstrata
class Veiculo(ABC):
    """
    Classe abstrata base para todos os veículos.
    Define o comportamento comum 'calcular_tarifa()'.
    """
    def __init__(self, tipo):
        self.tipo = tipo

    @abstractmethod
    def calcular_tarifa(self):
        """
        Método abstrato que deve ser implementado pelas subclasses.
        Retorna o valor da tarifa de pedágio para o veículo.
        """
        pass

# Subclasses Concretas
class Carro(Veiculo):
    """
    Representa um carro de passeio.
    """
    def __init__(self):
        super().__init__("Carro")
        self.tarifa_base = 5.50

    def calcular_tarifa(self):
        """
        Tarifa para carros.
        """
        return self.tarifa_base

class Moto(Veiculo):
    """
    Representa uma motocicleta.
    """
    def __init__(self):
        super().__init__("Moto")
        self.tarifa_base = 2.75 # Metade da tarifa do carro

    def calcular_tarifa(self):
        """
        Tarifa para motos.
        """
        return self.tarifa_base

class Caminhao(Veiculo):
    """
    Representa um caminhão com um número de eixos.
    """
    def __init__(self, numero_eixos):
        super().__init__("Caminhão")
        self.numero_eixos = numero_eixos
        self.tarifa_por_eixo = 3.00

    def calcular_tarifa(self):
        """
        Tarifa para caminhões (por eixo).
        """
        return self.numero_eixos * self.tarifa_por_eixo

# Classe Pedagio
class Pedagio:
    """
    Classe que simula o sistema de pedágio e processa o pagamento.
    """
    def processar_pagamento(self, veiculo: Veiculo):
        """
        Calcula e exibe a tarifa para um veículo específico.
        Demonstra o polimorfismo ao chamar calcular_tarifa().
        """
        tarifa = veiculo.calcular_tarifa()
        print(f"Veículo: {veiculo.tipo}")
        if isinstance(veiculo, Caminhao):
            print(f"  Eixos: {veiculo.numero_eixos}")
        print(f"  Tarifa a pagar: R$ {tarifa:.2f}")
        return tarifa

# Demonstração de Polimorfismo
if __name__ == "__main__":
    # Criação de objetos de diferentes subclasses
    carro1 = Carro()
    moto1 = Moto()
    caminhao_2eixos = Caminhao(numero_eixos=2)
    caminhao_4eixos = Caminhao(numero_eixos=4)

    # Criação do sistema de pedágio
    sistema_pedagio = Pedagio()

    print("--- Demonstração do Exercício 3: Veículos e Pedágio ---")

    # Lista de veículos para processamento (Array de superclasses)
    veiculos_na_fila = [carro1, moto1, caminhao_2eixos, carro1, caminhao_4eixos]

    total_arrecadado = 0
    for veiculo in veiculos_na_fila:
        total_arrecadado += sistema_pedagio.processar_pagamento(veiculo)
        print("-" * 30)

    print(f"Total arrecadado no pedágio: R$ {total_arrecadado:.2f}")
