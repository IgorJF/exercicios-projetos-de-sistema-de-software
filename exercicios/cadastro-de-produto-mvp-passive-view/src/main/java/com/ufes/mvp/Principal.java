/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.ufes.mvp;

import com.ufes.presenter.ProdutoPresenter;
import com.ufes.repository.IProdutoRepository;
import com.ufes.repository.ProdutoRepository;

/**
 *
 * @author igor.j.ferraz
 */
public class Principal {

    public static void main(String[] args) {
        IProdutoRepository repository = new ProdutoRepository();
        ProdutoPresenter presenter = new ProdutoPresenter(repository);
    }
}
