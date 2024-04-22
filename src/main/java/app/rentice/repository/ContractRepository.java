package app.rentice.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import app.rentice.model.Contract;

import java.util.List;

@Repository
public interface ContractRepository extends JpaRepository<Contract, Long>
{
    @Query(nativeQuery = true, value ="SELECT * from contracts where id_customer = ?")
	List<Contract> findContractByidCustomer(Long idCustomer);

    Contract findByIdContract(Long idContract);

    @Query(nativeQuery = true, value = "SELECT * FROM (SELECT * from contracts where id_customer = :idCustomer) as contractsCustomer WHERE " +
            "cro LIKE :keyword OR " +
            "wbecodice_commessa LIKE :keyword OR " +
            "area LIKE :keyword OR " +
            "cig LIKE :keyword OR " +
            "contratto_firmato LIKE :keyword OR " +
            "data_decorrenza LIKE :keyword OR "+
            "data_fine LIKE :keyword OR " +
            "data_ordine LIKE :keyword OR " +
            "data_stipulazione LIKE :keyword OR " +
            "lotto LIKE :keyword OR " +
            "motivazione_cedibilita LIKE :keyword OR " +
            "nomina_fornitore_responsabile_trattamento LIKE :keyword OR " +
            "quote LIKE :keyword OR " +
            "rif_contratto LIKE :keyword OR " +
            "termini_di_pagamento LIKE :keyword"
    )
    List<Contract> searchContractsByCustomer(@Param("keyword") String keyword, @Param("idCustomer") Long idCustomer);



}