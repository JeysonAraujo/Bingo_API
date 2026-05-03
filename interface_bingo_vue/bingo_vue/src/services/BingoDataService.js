import http from "@/services/http-common";

class BingoDataService {
  getAll(params = {}) {
    return http.get("/bingo", { params });
  }

  get(id) {
    return http.get(`/bingo/${id}`);
  }

  update(id, data) {
    return http.put(`/bingo/${id}`, data);
  }

  delete(id) {
    return http.delete(`/bingo/${id}`);
  }

  searchBingos(title) {
    return http.get(`/bingo/search`, { params: { title } });
  }

  getRoundsByBingo(id) {
    return http.get(`/bingo/${id}/rounds`);
  }

  getRound(id) {
    return http.get(`/rounds/${id}`);
  }

  create(data) {
    return http.post("/bingo", data);
  }

  createRound(bingoId, data) {
    return http.post(`/rounds/bingo/${bingoId}`, data);
  }

  updateRound(id, data) {
    return http.put(`/rounds/${id}`, data);
  }

  startRound(roundId) {
    return http.patch(`/rounds/${roundId}/start`);
  }

  finishRound(roundId) {
    return http.patch(`/rounds/${roundId}/finish`);
  }

  drawNumber(roundId, number) {
    return http.post(`/rounds/${roundId}/draw`, { number });
  }
}

export default new BingoDataService();
