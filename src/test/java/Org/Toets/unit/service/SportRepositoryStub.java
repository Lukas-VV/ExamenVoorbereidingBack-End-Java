package Org.Toets.unit.service;

import Org.Toets.Model.Sport;
import Org.Toets.Repository.SportRepository;
import org.springframework.data.domain.Example;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.repository.query.FluentQuery;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.function.Function;

public class SportRepositoryStub implements SportRepository {
    private List<Sport> sports;

    public SportRepositoryStub(){
        sports = new ArrayList<>();
        sports.add(new Sport("Voetbal",150));
    }

    @Override
    public List<Sport> findSportBySportPrice(int sportPrice) {
        List<Sport> result = new ArrayList<>();
        for (Sport sport : sports) {
            if (sport.getSportPrice() == sportPrice) {
                result.add(sport);
            }
        }
        return result;
    }

    @Override
    public List<Sport> findSportBySportName(String sportName){
        List<Sport> result =new ArrayList<>();
        for(Sport sport : sports){
            if(sport.getSportName().equals(sportName)){
                result.add(sport);
            }
        }
        return  result;
    }

    @Override
    public void flush() {

    }

    @Override
    public <S extends Sport> S saveAndFlush(S entity) {
        return null;
    }

    @Override
    public <S extends Sport> List<S> saveAllAndFlush(Iterable<S> entities) {
        return List.of();
    }

    @Override
    public void deleteAllInBatch(Iterable<Sport> entities) {

    }

    @Override
    public void deleteAllByIdInBatch(Iterable<Long> longs) {

    }

    @Override
    public void deleteAllInBatch() {

    }

    @Override
    public Sport getOne(Long aLong) {
        return null;
    }

    @Override
    public Sport getById(Long aLong) {
        return null;
    }

    @Override
    public Sport getReferenceById(Long aLong) {
        return null;
    }

    @Override
    public <S extends Sport> Optional<S> findOne(Example<S> example) {
        return Optional.empty();
    }

    @Override
    public <S extends Sport> List<S> findAll(Example<S> example) {
        return List.of();
    }

    @Override
    public <S extends Sport> List<S> findAll(Example<S> example, Sort sort) {
        return List.of();
    }

    @Override
    public <S extends Sport> Page<S> findAll(Example<S> example, Pageable pageable) {
        return null;
    }

    @Override
    public <S extends Sport> long count(Example<S> example) {
        return 0;
    }

    @Override
    public <S extends Sport> boolean exists(Example<S> example) {
        return false;
    }

    @Override
    public <S extends Sport, R> R findBy(Example<S> example, Function<FluentQuery.FetchableFluentQuery<S>, R> queryFunction) {
        return null;
    }

    @Override
    public <S extends Sport> S save(S entity) {
        return null;
    }

    @Override
    public <S extends Sport> List<S> saveAll(Iterable<S> entities) {
        return List.of();
    }

    @Override
    public Optional<Sport> findById(Long aLong) {
        return Optional.empty();
    }

    @Override
    public boolean existsById(Long aLong) {
        return false;
    }

    @Override
    public List<Sport> findAll() {
        return List.of();
    }

    @Override
    public List<Sport> findAllById(Iterable<Long> longs) {
        return List.of();
    }

    @Override
    public long count() {
        return 0;
    }

    @Override
    public void deleteById(Long aLong) {

    }

    @Override
    public void delete(Sport entity) {

    }

    @Override
    public void deleteAllById(Iterable<? extends Long> longs) {

    }

    @Override
    public void deleteAll(Iterable<? extends Sport> entities) {

    }

    @Override
    public void deleteAll() {

    }

    @Override
    public List<Sport> findAll(Sort sort) {
        return List.of();
    }

    @Override
    public Page<Sport> findAll(Pageable pageable) {
        return null;
    }
}
