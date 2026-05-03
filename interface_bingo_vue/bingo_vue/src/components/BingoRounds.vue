<template>
  <v-container>
    <h3>Rodadas do Bingo</h3>

    <v-btn
      color="primary"
      class="mb-4"
      :to="'/bingo/' + $route.params.id + '/round/create'"
    >
      <v-icon icon="mdi-plus-circle" class="mr-2" />
      Nova Rodada
    </v-btn>


    <v-table density="compact" fixed-header height="300px">
      <thead>
        <tr>
          <th class="text-center" style="font-weight: 700;">ID</th>
          <th class="text-center" style="font-weight: 700;">Premiação</th>
          <th class="text-center" style="font-weight: 700;">Status</th>
          <th class="text-center" style="font-weight: 700;">Modo Marcação</th>
          <th class="text-center" style="font-weight: 700;">Ações</th>
        </tr>
      </thead>

      <tbody>
        <tr v-if="rounds.length === 0">
          <td colspan="5" class="text-center py-4">
            <strong>Este bingo ainda não possui rodadas.</strong>
          </td>
        </tr>

        <tr v-for="r in rounds" :key="r.id">
          
          <td class="text-center">{{ r.id }}</td>

          <td class="text-center">{{ r.award }}</td>

          <td class="text-center">{{ r.roundStatus }}</td>

          <td class="text-center">{{r.markingModeEnum}}</td>

          <!-- <td>
            <span v-if="r.drawnNumbers && r.drawnNumbers.length">
              {{ r.drawnNumbers.map(n => n.number).join(', ') }}
            </span>
            <span v-else>
              Nenhum número sorteado
            </span>
          </td> -->


          <!-- AÇÕES -->
          <td class="text-center">

            <!-- VER NÚMEROS -->
            <v-btn
              size="small"
              color="primary"
              variant="outlined"
              class="mr-4"
              @click="openNumbersDialog(r)"
            >
              Nums. Sorteados
            </v-btn>

            <!-- EDITAR ROUND -->
            <v-btn
              icon
              size="small"
              color=""
              class="mr-2"
              :to="'/round/' + r.id + '/edit'"
            >
              <v-icon icon="mdi-text-box-edit" />
            </v-btn>
            
            <v-btn
              icon
              size="small"
              color="success"
              class="mr-2"
              @click="startRound(r.id)"
            >
              <v-icon icon="mdi-text-box-check" />
          </v-btn>

            <!-- FINALIZAR ROUND -->
            <v-btn
              icon
              size="small"
              color="error"
              class="mr-2"
              @click="finishRound(r.id)"
            >
              <v-icon icon="mdi-text-box-remove" />
            </v-btn>

          </td>
        </tr>
      </tbody>
    </v-table>

    <v-dialog v-model="dialogNumbers" max-width="500px">
      <v-card>
        <v-card-title class="text-h6">
          Números Sorteados — Round {{ selectedRound?.id }}
        </v-card-title>

        <v-card-text>
          <div v-if="selectedRound?.roundStatus?.toUpperCase() === 'WAITING'">
            A rodada ainda não começou.
          </div>

          <div v-else>
            <div class="d-flex flex-wrap gap-2">

              <!-- Bolinhas azuis -->
              <div
                v-for="num in selectedRound?.drawnNumbers"
                :key="num.id"
                class="number-ball"
              >
                {{ num.number }}
              </div>

            </div>

            <!-- Campo para adicionar número -->
            <div v-if="selectedRound?.roundStatus === 'IN_PROGRESS'" class="mt-4">
              <v-text-field
                v-model.number="newNumber"
                label="Novo número (1-75)"
                type="number"
                min="1"
                max="75"
              />

              <v-btn color="green" block @click="addNumber">
                Adicionar Número
              </v-btn>
            </div>
          </div>
          
        </v-card-text>

        <v-card-actions>
          <v-spacer></v-spacer>
          <v-btn color="red" text @click="dialogNumbers = false">Fechar</v-btn>
        </v-card-actions>
      </v-card>
    </v-dialog>

  </v-container>
</template>

<script>
import BingoDataService from "@/services/BingoDataService";

export default {
  name: "BingoRounds",

  data() {
    return {
      rounds: [],
      dialogNumbers: false,
      selectedRound: null,
      newNumber: null,

    };
  },

  mounted() {
    const bingoId = this.$route.params.id;

    BingoDataService.getRoundsByBingo(bingoId)
      .then(resp => {
        console.log("ROUNDS RECEBIDOS:", resp.data);

        // caso backend retorne objeto ao invés de array
        this.rounds = Array.isArray(resp.data) ? resp.data : [resp.data];
      })
      .catch(err => console.error(err));
  },

  methods: {
    viewNumbers(roundId) {
      this.$router.push(`/round/${roundId}/numbers`);
    },

    editRound(roundId) {
      this.$router.push(`/round/${roundId}/edit`);
    },

    startRound(roundId) {
      if (!confirm("Deseja iniciar esta rodada?")) return;

      BingoDataService.startRound(roundId)
        .then(() => {
          alert("Rodada iniciada!");
          this.refresh();
        })
        .catch(err => console.error(err));
    },

    finishRound(roundId) {
      if (!confirm("Deseja finalizar esta rodada?")) return;

      BingoDataService.finishRound(roundId)
        .then(() => {
          alert("Rodada finalizada!");
          this.refresh();
        })
        .catch(err => console.error(err));
    },

    refresh() {
      const bingoId = this.$route.params.id;

      BingoDataService.getRoundsByBingo(bingoId)
        .then(resp => {
          this.rounds = Array.isArray(resp.data) ? resp.data : [resp.data];
        });
    },

    //Numbers
    openNumbersDialog(round) {
      this.selectedRound = JSON.parse(JSON.stringify(round)); // evita reatividade quebrada
      this.dialogNumbers = true;
    },

    async addNumber() {
      //console.log("RESP API DRAW NUMBER:", resp.data);
      if (!this.newNumber || this.newNumber < 1 || this.newNumber > 75) {
        alert("Número deve ser entre 1 e 75");
        return;
      }

      try {
        const resp = await BingoDataService.drawNumber(
          this.selectedRound.id,
          this.newNumber
        );

        // Adiciona na lista interna do dialog
        this.selectedRound.drawnNumbers.push(resp.data);

        // Também atualiza a lista principal
        const r = this.rounds.find(r => r.id === this.selectedRound.id);
        r.drawnNumbers.push(resp.data);

        this.newNumber = null;

      } catch (e) {
        alert(e.response?.data?.message || "Erro ao adicionar número");
      }
    },

  }
};
</script>
<style scoped>
.number-ball {
  width: 40px;
  height: 40px;
  border-radius: 50%;
  background-color: #1976d2; /* azul */
  color: white;
  display: flex;
  align-items: center;
  justify-content: center;
  font-weight: bold;
  margin: 5px;
  font-size: 16px;
}
</style>
