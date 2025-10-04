package programa;

import java.awt.EventQueue;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.util.ArrayList;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;

public class FrameCliente extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private JTextField fieldIdCliente;
	private JTextField fieldNomeCliente;
	private JTextField fieldEmailCliente;
	private JTextField fieldIdadeCliente;
	private JTable tabelaCliente;
	private DefaultTableModel modelCliente;
	private JButton btnNovo;
	private JButton btnSalvar;
	private JButton btnEditar;
	private JButton btnExcluir;
	private JButton btnFechar;
	
	private static int ID_CLIENTE = 0;
	private static int NOME_CLIENTE = 1;
	private static int EMAIL_CLIENTE = 2;
	private static int IDADE_CLIENTE = 3;

	/**
	 * Launch the application.
	 */
	
	private static ArrayList<Cliente> listaClientes = new ArrayList<>();
	private static int proximoClienteId = 0;
	
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					FrameCliente frame = new FrameCliente();
					frame.setVisible(true);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}

	/**
	 * Create the frame.
	 */
	public FrameCliente() {
		setResizable(false);
		iniciarComponetes();
		setTitle("Cadastro de Clientes");
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 617, 502);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(null);
		
		JLabel lblIdCliente = new JLabel("Código");
		lblIdCliente.setBounds(21, 26, 77, 13);
		contentPane.add(lblIdCliente);
		
		fieldIdCliente = new JTextField();
		fieldIdCliente.setBounds(102, 23, 96, 18);
		fieldIdCliente.setEditable(false);
		contentPane.add(fieldIdCliente);
		fieldIdCliente.setColumns(10);
		
		JLabel lblNomeCliente = new JLabel("Nome");
		lblNomeCliente.setBounds(21, 57, 77, 13);
		contentPane.add(lblNomeCliente);
		
		fieldNomeCliente = new JTextField();	
		fieldNomeCliente.setBounds(102, 54, 460, 18);
		contentPane.add(fieldNomeCliente);
		fieldNomeCliente.setColumns(10);
		
		JLabel lblEmailCliente = new JLabel("Email");
		lblEmailCliente.setBounds(21, 94, 71, 12);
		contentPane.add(lblEmailCliente);
		
		fieldEmailCliente = new JTextField();
		fieldEmailCliente.setBounds(102, 91, 460, 18);
		contentPane.add(fieldEmailCliente);
		fieldEmailCliente.setColumns(10);
		
		JLabel lblIdadeCliente = new JLabel("Idade");
		lblIdadeCliente.setBounds(21, 129, 77, 12);
		contentPane.add(lblIdadeCliente);
		
		fieldIdadeCliente = new JTextField();
		fieldIdadeCliente.setBounds(102, 126, 96, 18);
		contentPane.add(fieldIdadeCliente);
		fieldIdadeCliente.setColumns(10);
		
		btnNovo = new JButton("Novo");
		btnNovo.setBounds(83, 167, 84, 21);
		contentPane.add(btnNovo);
		
		btnSalvar = new JButton("Salvar");
		btnSalvar.setBounds(177, 167, 84, 20);
		contentPane.add(btnSalvar);
		
		btnEditar = new JButton("Editar");
		btnEditar.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				editarCliente();
			}
		});
		btnEditar.setBounds(271, 167, 84, 20);
		contentPane.add(btnEditar);
		
		btnExcluir = new JButton("Excluir");
		btnExcluir.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				excluirCliente();
			}
		});
		btnExcluir.setBounds(365, 167, 84, 20);
		contentPane.add(btnExcluir);
		
		btnFechar = new JButton("Fechar");
		btnFechar.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				fechaJanelaCliente();
			}
		});
		btnFechar.setBounds(459, 167, 84, 20);
		contentPane.add(btnFechar);
		
		JScrollPane scrollPane = new JScrollPane();
		scrollPane.setBounds(55, 269, 501, 141);
		contentPane.add(scrollPane);
		
		tabelaCliente = new JTable();
		tabelaCliente.setRowSelectionAllowed(false);
		String[] colunas = {"C\u00F3digo", "Nome", "Email", "Idade"};
		modelCliente = new DefaultTableModel(colunas, 0);
		tabelaCliente.setModel(modelCliente);
		
		tabelaCliente.getColumnModel().getColumn(0).setPreferredWidth(50);
		tabelaCliente.getColumnModel().getColumn(1).setPreferredWidth(100);
		tabelaCliente.getColumnModel().getColumn(2).setPreferredWidth(100);
		tabelaCliente.getColumnModel().getColumn(3).setPreferredWidth(50);
		scrollPane.setViewportView(tabelaCliente);
		
		JLabel lblNewLabel = new JLabel("Tabela de Cliente");
		lblNewLabel.setBounds(255, 235, 111, 18);
		contentPane.add(lblNewLabel);
		
		setLocationRelativeTo(null);
		configurarEventos();
		configurarNavegacao();
		

	}
	
	public void iniciarComponetes() {
	}
	
	public void configurarNavegacao() {
		
		fieldNomeCliente.requestFocus();
		fieldNomeCliente.addKeyListener(new KeyAdapter() {
			public void keyPressed(KeyEvent e) {
				if(e.getKeyCode() == KeyEvent.VK_ENTER) {					
					fieldEmailCliente.requestFocus();
				}
			}
		});
		fieldEmailCliente.addKeyListener(new KeyAdapter() {
			public void keyPressed(KeyEvent e) {
				if(e.getKeyCode() == KeyEvent.VK_ENTER) {					
					fieldIdadeCliente.requestFocus();
				}
			}
		});
		fieldIdadeCliente.addKeyListener(new KeyAdapter() {
			public void keyPressed(KeyEvent e) {
				if(e.getKeyCode() == KeyEvent.VK_ENTER) {					
					btnSalvar.requestFocus();
				}
			}
		});
	}
	
	private void configurarEventos() {
		btnNovo.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				novo();
			}
		});
		btnSalvar.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				salvarCliente();
			}
		});
	}
	
	private void novo() {
		limpaTextField();
		fieldNomeCliente.requestFocus();
		JOptionPane.showMessageDialog(this, "Preencha os dados do cliente e clique em salvar.", "Novo registro", JOptionPane.INFORMATION_MESSAGE);
	}
	
	private void salvarCliente() {
		if(!validarTextFieldCliente()) {
			return;
		}
		
		try {
			Cliente cliente = new Cliente();
			cliente.setIdCliente(proximoClienteId);
			cliente.setNomeCliente(fieldNomeCliente.getText());
			cliente.setEmailCliente(fieldEmailCliente.getText());
			cliente.setIdadeCliente(Integer.parseInt(fieldIdadeCliente.getText()));
			
			listaClientes.add(cliente);
			
			atualizarTabelaCliente();
			limpaTextField();
			fieldNomeCliente.requestFocus();
			JOptionPane.showMessageDialog(
					this,
					"Cliente registrado com sucesso!",
					"Sucesso",
					JOptionPane.INFORMATION_MESSAGE
					);
			
		} catch(NumberFormatException e){
			JOptionPane.showMessageDialog(
					this,
					"A Idade do Cliente deve ser um número válido",
					"Erro de informalção",
					JOptionPane.ERROR_MESSAGE
					);
		}
	}
	
	private void atualizarTabelaCliente() {
		modelCliente.setRowCount(0);
		for(Cliente c : listaClientes) {
			Object[] registro = {
					c.getIdCliente(),
					c.getNomeCliente(),
					c.getEmailCliente(),
					c.getIdadeCliente()
			};
			modelCliente.addRow(registro);
		}
	}
	
	
	private boolean validarTextFieldCliente() {
		if(fieldNomeCliente.getText().trim().isEmpty())
		{
			JOptionPane.showMessageDialog(this, "O nome do cliente é obrigatório.", "Erro de informação", JOptionPane.ERROR_MESSAGE);
			fieldNomeCliente.requestFocus();
			return false;
		}
		if(fieldEmailCliente.getText().trim().isEmpty())
		{
			JOptionPane.showMessageDialog(this, "O email do cliente é obrigatório.", "Erro de informação", JOptionPane.ERROR_MESSAGE);
			fieldEmailCliente.requestFocus();
			return false;
		}
		if(fieldIdadeCliente.getText().trim().isEmpty())
		{
			JOptionPane.showMessageDialog(this, "A idade do cliente é obrigatório.", "Erro de informação", JOptionPane.ERROR_MESSAGE);
			fieldIdadeCliente.requestFocus();
			return false;
		}
		
		return true;
	}
	
	private void limpaTextField() {
		fieldIdCliente.setText("");
		fieldNomeCliente.setText("");
		fieldEmailCliente.setText("");
		fieldIdadeCliente.setText("");
	}
	
	private void fechaJanelaCliente() {
		dispose();
	}
	
	private void carregarClienteSelecionado() {
		int linhaSelecionada = tabelaCliente.getSelectedRow();
		if (linhaSelecionada != -1 ) {
			fieldIdCliente.setText(String.valueOf(modelCliente.getValueAt(linhaSelecionada, ID_CLIENTE)));
			fieldNomeCliente.setText((String)modelCliente.getValueAt(linhaSelecionada, NOME_CLIENTE));
			fieldEmailCliente.setText((String)modelCliente.getValueAt(linhaSelecionada, EMAIL_CLIENTE));
			fieldIdadeCliente.setText(String.valueOf(modelCliente.getValueAt(linhaSelecionada, IDADE_CLIENTE)));
		}
	}
	
	private void editarCliente() {
		int linhaSelecionada = tabelaCliente.getSelectedRow();
		if (linhaSelecionada == -1) {
			JOptionPane.showMessageDialog(this, "Selecione um Cliente na tabela", "Aviso", JOptionPane.INFORMATION_MESSAGE);
			return;
		}
		if(!validarTextFieldCliente()) {
			return;
		}
		
		try {
			int idCliente = Integer.parseInt(fieldIdCliente.getText().trim());
			
			Cliente cliente = buscarClientePorId(idCliente);
			
			if(cliente == null) {
				JOptionPane.showMessageDialog(
						this,
						"Cliente selecionado não existe",
						"Erro de informação",
						JOptionPane.ERROR_MESSAGE
						);
				return;
			}
			
			cliente.setIdCliente(Integer.parseInt(fieldIdCliente.getText().trim()));
			cliente.setNomeCliente(fieldNomeCliente.getText());
			cliente.setEmailCliente(fieldEmailCliente.getText());
			cliente.setIdadeCliente(Integer.parseInt(fieldIdadeCliente.getText()));
			
			listaClientes.add(cliente);
			
			atualizarTabelaCliente();
			limpaTextField();
			fieldNomeCliente.requestFocus();
			JOptionPane.showMessageDialog(
					this,
					"Cliente registrado com sucesso!",
					"Sucesso",
					JOptionPane.INFORMATION_MESSAGE);
			
		} catch(NumberFormatException e){
			JOptionPane.showMessageDialog(
					this,
					"A Idade do Cliente deve ser um número válido",
					"Erro de informação",
					JOptionPane.ERROR_MESSAGE);
		}
	}
	
	private void excluirCliente() {
		int linhaSelecionada = tabelaCliente.getSelectedRow();
		if (linhaSelecionada == -1) {
			JOptionPane.showMessageDialog(this, "Selecione um Cliente na tabela", "Aviso", JOptionPane.INFORMATION_MESSAGE);
			return;
		}
		int resposta = JOptionPane.showConfirmDialog("Deseja realemnte fazer isso?", "Aviso", JOptionPane.YES_NO_OPTION);
		if(resposta == JOptionPane.YES_OPTION) {
			int idCliente = Integer.parseInt(fieldIdCliente.getText().trim());
			
			listaClientes.removeIf(c -> c.getIdCliente()== idCliente);
			
			modelCliente.removeRow(linhaSelecionada);
			

		}
		limpaTextField();
	}
	
	private Cliente buscarClientePorId(int idCliente) {
		return listaClientes.stream().filter(c -> c.getIdCliente() == idCliente).findFirst().orElse(null);
	}
}
