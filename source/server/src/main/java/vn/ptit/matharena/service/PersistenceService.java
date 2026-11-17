package vn.ptit.matharena.service;
import jakarta.persistence.*;
import java.time.Instant;
import java.util.*;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import vn.ptit.matharena.dto.*;
import vn.ptit.matharena.entity.*;
import vn.ptit.matharena.game.Rules;
import vn.ptit.matharena.game.MathExpression;
import vn.ptit.matharena.dto.ApiException;

/** Khung nhóm: triển khai các TODO theo docs/PHAN_CONG_CONG_VIEC.md. */
@Service
@Transactional
public class PersistenceService {
    @PersistenceContext private EntityManager em;
    public record CreatedMatch(Match match, List<MatchQuestion> questions) {}

    // TODO(TV1): triển khai user.
    public User user(long id) {
        throw new ApiException(501, "Chưa triển khai: PersistenceService.user (TV1).");
    }

    // TODO(TV1): triển khai requireActive.
    public void requireActive(long id) {
        throw new ApiException(501, "Chưa triển khai: PersistenceService.requireActive (TV1).");
    }

    // TODO(TV1): triển khai requirePlayer.
    public void requirePlayer(long id) {
        throw new ApiException(501, "Chưa triển khai: PersistenceService.requirePlayer (TV1).");
    }

    // TODO(TV1): triển khai roomFor.
    public Room roomFor(long userId) {
        throw new ApiException(501, "Chưa triển khai: PersistenceService.roomFor (TV1).");
    }

    // TODO(TV1): triển khai room.
    public Room room(long id) {
        throw new ApiException(501, "Chưa triển khai: PersistenceService.room (TV1).");
    }

    // TODO(TV1): triển khai createRoom.
    public Room createRoom(long owner,String mode,Instant now) {
        throw new ApiException(501, "Chưa triển khai: PersistenceService.createRoom (TV1).");
    }

    // TODO(TV1): triển khai joinRoom.
    public Room joinRoom(long player,String code,Instant now) {
        throw new ApiException(501, "Chưa triển khai: PersistenceService.joinRoom (TV1).");
    }

    // TODO(TV1): triển khai roomMembers.
    public List<RoomMember> roomMembers(long room) {
        throw new ApiException(501, "Chưa triển khai: PersistenceService.roomMembers (TV1).");
    }

    // TODO(TV1): triển khai ready.
    public Room ready(long player,boolean ready) {
        throw new ApiException(501, "Chưa triển khai: PersistenceService.ready (TV1).");
    }

    // TODO(TV1): triển khai leaveRoom.
    public void leaveRoom(long player) {
        throw new ApiException(501, "Chưa triển khai: PersistenceService.leaveRoom (TV1).");
    }

    // TODO(TV1): triển khai roomView.
    public Map<String,Object> roomView(Room r) {
        throw new ApiException(501, "Chưa triển khai: PersistenceService.roomView (TV1).");
    }

    // TODO(TV2): triển khai createMatch.
    public CreatedMatch createMatch(String mode,String type,Long roomId,Long bracketId,long a,long b,Instant now) {
        throw new ApiException(501, "Chưa triển khai: PersistenceService.createMatch (TV2).");
    }

    // TODO(TV2): triển khai appendQuestion.
    public MatchQuestion appendQuestion(long matchId,int order) {
        throw new ApiException(501, "Chưa triển khai: PersistenceService.appendQuestion (TV2).");
    }

    // TODO(TV2): triển khai issue.
    public Attempt issue(long question,long user,Instant now,Instant deadline) {
        throw new ApiException(501, "Chưa triển khai: PersistenceService.issue (TV2).");
    }

    // TODO(TV2): triển khai accept.
    public boolean accept(long id,String option,long elapsed,Instant at) {
        throw new ApiException(501, "Chưa triển khai: PersistenceService.accept (TV2).");
    }

    // TODO(TV2): triển khai score.
    public void score(long attemptId,boolean correct,int points,boolean expired) {
        throw new ApiException(501, "Chưa triển khai: PersistenceService.score (TV2).");
    }

    // TODO(TV3): triển khai connection.
    public void connection(long match,long player,Instant at) {
        throw new ApiException(501, "Chưa triển khai: PersistenceService.connection (TV3).");
    }

    // TODO(TV2 + TV3 + TV4): triển khai finish.
    public boolean finish(long matchId,String status,Long winner,String reason,Instant now) {
        throw new ApiException(501, "Chưa triển khai: PersistenceService.finish (TV2 + TV3 + TV4).");
    }

    // TODO(TV2 + TV4): triển khai recoverInterrupted.
    public void recoverInterrupted() {
        throw new ApiException(501, "Chưa triển khai: PersistenceService.recoverInterrupted (TV2 + TV4).");
    }

    // TODO(TV1): triển khai profile.
    public Map<String,Object> profile(long userId) {
        throw new ApiException(501, "Chưa triển khai: PersistenceService.profile (TV1).");
    }

    // TODO(TV3): triển khai rankings.
    public List<Map<String,Object>> rankings() {
        throw new ApiException(501, "Chưa triển khai: PersistenceService.rankings (TV3).");
    }

    // TODO(TV2): triển khai history.
    public List<Map<String,Object>> history(long userId) {
        throw new ApiException(501, "Chưa triển khai: PersistenceService.history (TV2).");
    }

    // TODO(TV2): triển khai matchDetail.
    public Map<String,Object> matchDetail(long id,long viewer) {
        throw new ApiException(501, "Chưa triển khai: PersistenceService.matchDetail (TV2).");
    }

    // TODO(TV4): triển khai createTournament.
    public Tournament createTournament(long owner,String name,int capacity,Instant now) {
        throw new ApiException(501, "Chưa triển khai: PersistenceService.createTournament (TV4).");
    }

    // TODO(TV4): triển khai tournament.
    public Tournament tournament(long id) {
        throw new ApiException(501, "Chưa triển khai: PersistenceService.tournament (TV4).");
    }

    // TODO(TV4): triển khai joinTournament.
    public Tournament joinTournament(long userId,String code,Instant now) {
        throw new ApiException(501, "Chưa triển khai: PersistenceService.joinTournament (TV4).");
    }

    // TODO(TV4): triển khai tournamentMembers.
    public List<TournamentMember> tournamentMembers(long id) {
        throw new ApiException(501, "Chưa triển khai: PersistenceService.tournamentMembers (TV4).");
    }

    // TODO(TV4): triển khai cancelTournament.
    public List<Long> cancelTournament(long id,long owner) {
        throw new ApiException(501, "Chưa triển khai: PersistenceService.cancelTournament (TV4).");
    }

    // TODO(TV4): triển khai leaveTournament.
    public void leaveTournament(long id,long user) {
        throw new ApiException(501, "Chưa triển khai: PersistenceService.leaveTournament (TV4).");
    }

    // TODO(TV4): triển khai startTournament.
    public void startTournament(long id,long owner,Instant now) {
        throw new ApiException(501, "Chưa triển khai: PersistenceService.startTournament (TV4).");
    }

    // TODO(TV4): triển khai readyBrackets.
    public List<Bracket> readyBrackets() {
        throw new ApiException(501, "Chưa triển khai: PersistenceService.readyBrackets (TV4).");
    }

    // TODO(TV4): triển khai tournamentView.
    public Map<String,Object> tournamentView(long id) {
        throw new ApiException(501, "Chưa triển khai: PersistenceService.tournamentView (TV4).");
    }

    // TODO(TV4): triển khai tournamentViewFor.
    public Map<String,Object> tournamentViewFor(long id,long viewer) {
        throw new ApiException(501, "Chưa triển khai: PersistenceService.tournamentViewFor (TV4).");
    }

    // TODO(TV4): triển khai tournaments.
    public List<Map<String,Object>> tournaments(long viewer) {
        throw new ApiException(501, "Chưa triển khai: PersistenceService.tournaments (TV4).");
    }

    // TODO(TV4): triển khai adminUsers.
    public Map<String,Object> adminUsers(int page,int size,Long id,String role,String status,String search) {
        throw new ApiException(501, "Chưa triển khai: PersistenceService.adminUsers (TV4).");
    }

    // TODO(TV4): triển khai userStatus.
    public void userStatus(long id,String status,long admin) {
        throw new ApiException(501, "Chưa triển khai: PersistenceService.userStatus (TV4).");
    }

    // TODO(TV4): triển khai adminQuestions.
    public Map<String,Object> adminQuestions(int page,int size,Long id,String difficulty,String status,String search) {
        throw new ApiException(501, "Chưa triển khai: PersistenceService.adminQuestions (TV4).");
    }

    // TODO(TV4): triển khai saveQuestion.
    public Question saveQuestion(Long id,Question input) {
        throw new ApiException(501, "Chưa triển khai: PersistenceService.saveQuestion (TV4).");
    }

    // TODO(TV4): triển khai hideQuestion.
    public void hideQuestion(long id) {
        throw new ApiException(501, "Chưa triển khai: PersistenceService.hideQuestion (TV4).");
    }

    // TODO(TV4): triển khai adminStats.
    public Map<String,Object> adminStats() {
        throw new ApiException(501, "Chưa triển khai: PersistenceService.adminStats (TV4).");
    }

}
